package com.example.lottery.model;

public enum Prize {
    NONE(0, "沒中..."),
    FIRST(500, "中講! 頭獎 500！"),
    SECOND(200, "中講! 貳獎 200！");

    private final int reward;
    private final String message;

    Prize(int reward, String message) {
        this.reward = reward;
        this.message = message;
    }

    public int getReward() {
        return reward;
    }

    public String getMessage() {
        return message;
    }
}
