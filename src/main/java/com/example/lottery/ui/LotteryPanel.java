package com.example.lottery.ui;

import java.awt.BorderLayout;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import com.example.lottery.model.LotteryEngine;
import com.example.lottery.model.Player;
import com.example.lottery.model.Prize;


public class LotteryPanel extends JPanel {
    private final Player player;
    private final StatsPanel statsPanel;
    private final JLabel resultLabel;
    private final JTextArea historyArea;


    public LotteryPanel(Player player, StatsPanel statsPanel) {
        this.player = player;
        this.statsPanel = statsPanel;

        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel();
        JButton drawOneBtn = new JButton("抽一次 (50元)");
        JButton drawTenBtn = new JButton("抽十次 (500元)");

        resultLabel = new JLabel("請點擊抽獎！", SwingConstants.CENTER);
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 20));

        drawOneBtn.addActionListener(e -> doDraw(1));
        drawTenBtn.addActionListener(e -> doDraw(10));

        buttonPanel.add(drawOneBtn);
        buttonPanel.add(drawTenBtn);

        // 歷史紀錄區
        historyArea = new JTextArea(10, 30);
        historyArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(historyArea);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(resultLabel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        updateHistory();
    }

    private void doDraw(int times) {
        Prize lastPrize = Prize.NONE;
        for (int i = 0; i < times; i++) {
            lastPrize = LotteryEngine.draw(player);
        }
        resultLabel.setText(lastPrize.getMessage());
        statsPanel.updateStats();
        updateHistory();
    }

    private void updateHistory() {
        StringBuilder sb = new StringBuilder();
        for (String record : player.getDrawHistory()) {
            sb.append(record).append("\n");
        }
        historyArea.setText(sb.toString());
        historyArea.setCaretPosition(historyArea.getDocument().getLength()); // 自動捲到最底
    }
}
