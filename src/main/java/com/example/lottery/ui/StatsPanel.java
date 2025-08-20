package com.example.lottery.ui;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;

import com.example.lottery.model.Player;

public class StatsPanel extends JPanel {
    private final Player player;
    private final JLabel statsLabel;

    public StatsPanel(Player player) {
        this.player = player;
        this.statsLabel = new JLabel();
        setLayout(new BorderLayout());
        add(statsLabel, BorderLayout.CENTER);
        updateStats();
    }

    public void updateStats() {
        double firstRate = (player.draws == 0) ? 0 : (double) player.firstCount / player.draws * 100;
        double secondRate = (player.draws == 0) ? 0 : (double) player.secondCount / player.draws * 100;
        double ev = (player.draws == 0) ? 0 : (double) player.totalReward / player.draws;

        statsLabel.setText(String.format(
            "<html>抽獎次數: %d<br>" +
            "頭獎: %d (%.2f%%)<br>" +
            "貳獎: %d (%.2f%%)<br>" +
            "槓龜: %d<br>" +
            "最大連槓次數: %d<br>" +
            "最大連中次數: %d<br>" +
            "總花費: %d 元<br>" +
            "總獲得: %d 元<br>" +
            "平均回饋 (期望值): %.2f 元</html>",
            player.draws, player.firstCount, firstRate,
            player.secondCount, secondRate,
            player.noneCount,
            player.maxLossStreak,
            player.maxConsecutiveWins,
            player.draws * 50, player.totalReward, ev
        ));
    }
}
