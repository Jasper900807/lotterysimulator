package com.example.lottery.model;

import java.util.Random;

public class LotteryEngine {
    private static final double P1_BASE = 0.048; // 頭獎基準
    private static final double P2_BASE = 0.096; // 貳獎基準
    private static final Random rand = new Random();

    public static Prize draw(Player p) {
    p.draws++;

        // Step 1: 保底檢查
        boolean forceWin = false;
        if (p.draws <= 5 && p.lossStreak == 4) forceWin = true; // 第 5 抽保底
        if (p.lossStreak == 19) forceWin = true;                // 第 20 抽保底

        Prize prize;
        if (forceWin) {
            prize = (rand.nextDouble() < P1_BASE / (P1_BASE + P2_BASE)) ? Prize.FIRST : Prize.SECOND;
        } else {
            // Step 2: 連中抑制
            double cd = 1.0;
            if (p.lastWin && p.consecutiveWins >= 1) cd = 0.3;

            double p1_eff = P1_BASE * cd;
            double p2_eff = P2_BASE * cd;
            if (p1_eff + p2_eff > 0.99) {
                double scale = 0.99 / (p1_eff + p2_eff);
                p1_eff *= scale;
                p2_eff *= scale;
            }

            double r = rand.nextDouble();
            if (r < p1_eff) prize = Prize.FIRST;
            else if (r < p1_eff + p2_eff) prize = Prize.SECOND;
            else prize = Prize.NONE;
        }

        // Step 3: 更新狀態
        if (prize == Prize.NONE) {
            p.lossStreak++;
            if (p.lossStreak > p.maxLossStreak) {
                p.maxLossStreak = p.lossStreak;
            }
            p.lastWin = false;
            p.consecutiveWins = 0;
            p.noneCount++;
        } else {
            p.lossStreak = 0;
            if (p.lastWin) p.consecutiveWins++;
            else p.consecutiveWins = 1;
            if (p.consecutiveWins > p.maxConsecutiveWins) {
                p.maxConsecutiveWins = p.consecutiveWins;
            }
            p.lastWin = true;

            if (prize == Prize.FIRST) p.firstCount++;
            else if (prize == Prize.SECOND) p.secondCount++;
            p.totalReward += prize.getReward();
        }

        // 新增抽獎紀錄
        String record = String.format("第%d抽：%s，獎金：%d 元，累積獲得：%d 元", p.draws, prize.getMessage(), prize.getReward(), p.totalReward);
        p.addDrawHistory(record);

        return prize;
    }
}
