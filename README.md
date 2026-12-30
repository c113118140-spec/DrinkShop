# 小巫手搖飲點餐系統

一個用 JavaFX 手寫畫面的手搖飲點餐程式。左邊是 8 項飲料菜單，點選飲料後可以在右邊選大小杯、甜度、冰塊和加料，加入購物車後自動計算小計、折扣和總計，結帳時輸入付款金額會算找零。

## 操作影片

https://youtu.be/fQxGci5iCC0

## 執行畫面

![主畫面](screenshots/main.png)

![輸入錯誤時的提醒](screenshots/error.png)

## 功能

- 菜單有 8 項飲料，每項都有圖片、介紹和價格，點卡片或「選這杯」就能選取
- 大小杯選擇：大杯加 10 元（RadioButton）
- 甜度和冰塊選項：正常糖到無糖、正常冰到溫的（ComboBox）
- 加料：珍珠、布丁、椰果，每種加 10 元（CheckBox）
- 數量可以按 + / - 調整，也可以直接輸入，按 Enter 直接加入購物車
- 購物車用清單顯示每一筆，可以刪除選取項目或全部清空
- 滿 300 元打 9 折，自動顯示小計、折扣和總計
- 結帳輸入付款金額，自動計算找零
- 數量或付款金額輸入文字、金額不足時，顯示紅字提醒，程式不會當掉

## 程式架構

- `App.java`：主程式，用 Java 手寫畫面（BorderPane、GridPane、VBox、HBox），處理按鈕事件
- `Drink.java`：自己寫的類別，保存一項飲料的名稱、價格、圖片和介紹
- `OrderItem.java`：自己寫的類別，保存購物車裡的一筆訂單，負責計算單價和小計
- `style.css`：畫面的樣式，放在 `src/main/resources/css/`
- 飲料圖片放在 `src/main/resources/images/`

## 怎麼執行

用 NetBeans 開啟這個資料夾（File → Open Project），按上方工具列的綠色執行鈕（Run Project）即可。`pom.xml` 已經設定好 JavaFX，第一次開啟會自動下載。

也可以用 Maven 指令：

```
mvn clean javafx:run
```

## 作者

資訊管理系 巫亭叡（c113118140）
