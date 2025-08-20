package com.example.lottery.model;

import java.util.ArrayList;
import java.util.List;

public class Player {
    public int draws = 0;
    public int lossStreak = 0;
    public boolean lastWin = false;
    public int consecutiveWins = 0;

    public int firstCount = 0;
    public int secondCount = 0;
    public int noneCount = 0;
    public int totalReward = 0;


    // 最大連槓與最大連中
    public int maxLossStreak = 0;
    public int maxConsecutiveWins = 0;

    // 抽獎紀錄
    private final List<String> drawHistory = new ArrayList<>();

    public void addDrawHistory(String record) {
        drawHistory.add(record);
    }

    public List<String> getDrawHistory() {
        return drawHistory;
    }
}
