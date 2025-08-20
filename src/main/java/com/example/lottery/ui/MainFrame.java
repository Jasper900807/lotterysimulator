package com.example.lottery.ui;

import javax.swing.JFrame;

import com.example.lottery.model.Player;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("抽獎模擬器");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Player player = new Player();
        StatsPanel statsPanel = new StatsPanel(player);
        LotteryPanel lotteryPanel = new LotteryPanel(player, statsPanel);

        add(lotteryPanel, "Center");
        add(statsPanel, "South");

        setVisible(true);
    }
}
