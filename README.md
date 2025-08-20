# Lottery Simulator

本專案是一個簡易的 Java Swing 抽獎模擬器，支援頭獎、貳獎、未中等獎項，並具備保底與連中抑制等機制，適合用於機率體驗與統計分析。

## 功能特色
- 支援單抽、十連抽
- 顯示每次抽獎結果與累積紀錄
- 統計抽獎次數、各獎項中獎率、最大連槓/連中次數、平均回饋等
- 保底機制與連中抑制，模擬真實抽獎體驗

## 執行環境
- Java 21
- Maven 3.x
- 作業系統：Windows/Linux/Mac 均可

## 專案結構
```
lotterysimulator/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/lottery/
│   │   │       ├── App.java
│   │   │       ├── model/
│   │   │       │   ├── LotteryEngine.java
│   │   │       │   ├── Player.java
│   │   │       │   └── Prize.java
│   │   │       └── ui/
│   │   │           ├── LotteryPanel.java
│   │   │           ├── MainFrame.java
│   │   │           └── StatsPanel.java
│   └── resources/
└── target/
```

## 如何編譯與執行
1. 安裝 [Java 21](https://adoptium.net/) 與 [Maven](https://maven.apache.org/)
2. 於專案根目錄執行：
   ```
   mvn clean package
   ```
3. 執行主程式：
   ```
   java -cp target/classes com.example.lottery.App
   ```

## 主要檔案說明
- `App.java`：程式進入點，啟動 Swing 主視窗
- `model/Prize.java`：獎項定義與機率
- `model/LotteryEngine.java`：抽獎邏輯與保底/連中抑制
- `model/Player.java`：玩家狀態與紀錄
- `ui/MainFrame.java`：主視窗
- `ui/LotteryPanel.java`：抽獎操作與紀錄顯示
- `ui/StatsPanel.java`：統計資訊顯示

## 機率與期望值
- 頭獎基準機率：4.8%
- 貳獎基準機率：9.6%
- 未中：其餘
- 期望值計算方式：`期望值 = (頭獎機率×500) + (貳獎機率×100) + (未中×0)`
- 實際期望值會因保底與連中抑制略有變動

## 授權
MIT License
