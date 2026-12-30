package mis.drinkshop;

import java.util.ArrayList;
import java.util.List;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * 小巫手搖飲點餐系統。
 *
 * 畫面全部用 Java 程式手寫（沒有用 FXML），
 * 用到 BorderPane、GridPane、VBox、HBox 四種佈局容器。
 *
 * 除了上課點餐系統原本的選商品、加入購物車、算總價之外，
 * 另外加了：甜度和冰塊選項、加料、大小杯、
 * 滿 300 元打 9 折、付款找零、刪除購物車項目。
 */
public class App extends Application {

    // 菜單：8 項商品，每項都是一個 Drink 物件
    private final Drink[] menu = {
        new Drink("珍珠奶茶", 60, "pearl-milk-tea.png", "招牌，黑糖珍珠"),
        new Drink("四季春青茶", 35, "spring-tea.png", "清爽回甘"),
        new Drink("冬瓜檸檬", 50, "winter-melon.png", "酸甜解渴"),
        new Drink("芒果冰沙", 75, "mango.png", "夏季限定"),
        new Drink("抹茶拿鐵", 70, "matcha.png", "京都抹茶粉"),
        new Drink("草莓牛奶", 65, "strawberry.png", "新鮮草莓打的"),
        new Drink("百香雙響炮", 55, "passion.png", "珍珠加椰果"),
        new Drink("芋頭鮮奶", 70, "taro.png", "大甲芋頭泥"),
    };

    private Drink selectedDrink;                 // 目前選到的飲料
    private final ObservableList<OrderItem> cart = FXCollections.observableArrayList();

    // 右邊選項區的元件
    private Label selectedLabel;
    private RadioButton mediumRadio;
    private RadioButton largeRadio;
    private ComboBox<String> sweetnessBox;
    private ComboBox<String> iceBox;
    private CheckBox pearlCheck;
    private CheckBox puddingCheck;
    private CheckBox coconutCheck;
    private TextField quantityField;

    // 購物車和結帳區的元件
    private ListView<OrderItem> cartList;
    private Label subtotalLabel;
    private Label discountLabel;
    private Label totalLabel;
    private TextField paymentField;
    private Label messageLabel;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setTop(buildHeader());
        root.setCenter(buildMenuGrid());
        root.setRight(buildOrderPanel());

        Scene scene = new Scene(root, 1040, 700);
        scene.getStylesheets().add(
                getClass().getResource("/css/style.css").toExternalForm());

        stage.setTitle("小巫手搖飲點餐系統");
        stage.setScene(scene);
        stage.show();

        // 一開始先選第一項，右邊才不會是空的
        selectDrink(menu[0]);
    }

    /** 上方標題列：店名、介紹和優惠訊息。 */
    private HBox buildHeader() {
        ImageView logo = new ImageView(loadImage("logo.png"));
        logo.setFitWidth(58);
        logo.setFitHeight(58);

        Label title = new Label("小巫手搖飲");
        title.getStyleClass().add("shop-title");
        Label subtitle = new Label("點一杯喜歡的，甜度冰塊自己選");
        subtitle.getStyleClass().add("shop-subtitle");
        VBox titleBox = new VBox(2, title, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label promo = new Label("滿 300 元打 9 折");
        promo.getStyleClass().add("promo");

        HBox header = new HBox(14, logo, titleBox, spacer, promo);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(14, 20, 10, 20));
        header.getStyleClass().add("header");
        return header;
    }

    /** 中間菜單：GridPane 排成 4 欄，8 項商品。 */
    private ScrollPane buildMenuGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(14);
        grid.setVgap(14);
        grid.setPadding(new Insets(16));

        for (int i = 0; i < menu.length; i++) {
            grid.add(buildDrinkCard(menu[i]), i % 4, i / 4);
        }

        ScrollPane scroll = new ScrollPane(grid);
        scroll.setFitToWidth(true);
        scroll.getStyleClass().add("menu-scroll");
        return scroll;
    }

    /** 一張商品卡片：圖片、名稱、介紹、價格和「選這杯」按鈕。 */
    private VBox buildDrinkCard(Drink drink) {
        ImageView image = new ImageView(loadImage(drink.getImageFile()));
        image.setFitWidth(132);
        image.setFitHeight(104);
        image.setPreserveRatio(true);

        Label name = new Label(drink.getName());
        name.getStyleClass().add("drink-name");
        Label intro = new Label(drink.getIntro());
        intro.getStyleClass().add("drink-intro");
        Label price = new Label("中杯 $" + drink.getPrice());
        price.getStyleClass().add("drink-price");

        Button chooseButton = new Button("選這杯");
        chooseButton.getStyleClass().add("choose-button");
        chooseButton.setOnAction(e -> selectDrink(drink));

        VBox card = new VBox(5, image, name, intro, price, chooseButton);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(12, 10, 12, 10));
        card.getStyleClass().add("drink-card");
        // 點整張卡片也可以選
        card.setOnMouseClicked(e -> selectDrink(drink));
        return card;
    }

    /** 右邊面板：選項、購物車和結帳。 */
    private VBox buildOrderPanel() {
        selectedLabel = new Label();
        selectedLabel.getStyleClass().add("selected-drink");

        // 大小杯（RadioButton）
        ToggleGroup sizeGroup = new ToggleGroup();
        mediumRadio = new RadioButton("中杯");
        largeRadio = new RadioButton("大杯 +$10");
        mediumRadio.setToggleGroup(sizeGroup);
        largeRadio.setToggleGroup(sizeGroup);
        mediumRadio.setSelected(true);
        HBox sizeBox = new HBox(16, new Label("大小："), mediumRadio, largeRadio);

        // 甜度和冰塊（ComboBox）
        sweetnessBox = new ComboBox<>(FXCollections.observableArrayList(
                "正常糖", "少糖", "半糖", "微糖", "無糖"));
        sweetnessBox.setValue("半糖");
        iceBox = new ComboBox<>(FXCollections.observableArrayList(
                "正常冰", "少冰", "微冰", "去冰", "溫的"));
        iceBox.setValue("少冰");
        HBox sweetBox = new HBox(8, new Label("甜度："), sweetnessBox,
                new Label("冰塊："), iceBox);

        // 加料（CheckBox，每種 +10 元）
        pearlCheck = new CheckBox("珍珠");
        puddingCheck = new CheckBox("布丁");
        coconutCheck = new CheckBox("椰果");
        HBox toppingBox = new HBox(12, new Label("加料："),
                pearlCheck, puddingCheck, coconutCheck);

        // 數量：可以打字，也可以按 + / -（打錯字時要提醒，不能當掉）
        quantityField = new TextField("1");
        quantityField.setPrefWidth(56);
        quantityField.setAlignment(Pos.CENTER);
        Button minusButton = new Button("-");
        Button plusButton = new Button("+");
        minusButton.setOnAction(e -> changeQuantity(-1));
        plusButton.setOnAction(e -> changeQuantity(1));
        quantityField.setOnAction(e -> addToCart()); // 在數量欄按 Enter 直接加入
        HBox quantityBox = new HBox(8, new Label("數量："),
                minusButton, quantityField, plusButton);
        quantityBox.setAlignment(Pos.CENTER_LEFT);

        Button addButton = new Button("加入購物車");
        addButton.getStyleClass().add("add-button");
        addButton.setMaxWidth(Double.MAX_VALUE);
        addButton.setOnAction(e -> addToCart());

        // 購物車清單
        Label cartTitle = new Label("購物車");
        cartTitle.getStyleClass().add("section-title");
        cartList = new ListView<>(cart);
        cartList.setPrefHeight(150);

        Button deleteButton = new Button("刪除選取項目");
        deleteButton.setOnAction(e -> deleteSelected());
        Button clearButton = new Button("清空");
        clearButton.setOnAction(e -> {
            cart.clear();
            updateTotals();
            showMessage("");
        });
        HBox cartButtons = new HBox(10, deleteButton, clearButton);

        // 金額
        subtotalLabel = new Label("小計：$0");
        discountLabel = new Label("折扣：-$0");
        totalLabel = new Label("總計：$0");
        totalLabel.getStyleClass().add("total");

        // 付款和找零
        paymentField = new TextField();
        paymentField.setPromptText("輸入付款金額");
        paymentField.setPrefWidth(120);
        Button checkoutButton = new Button("結帳");
        checkoutButton.getStyleClass().add("checkout-button");
        checkoutButton.setOnAction(e -> checkout());
        paymentField.setOnAction(e -> checkout()); // 按 Enter 也可以結帳
        HBox paymentBox = new HBox(8, new Label("付款："),
                paymentField, checkoutButton);
        paymentBox.setAlignment(Pos.CENTER_LEFT);

        messageLabel = new Label("");
        messageLabel.getStyleClass().add("message");
        messageLabel.setWrapText(true);

        VBox panel = new VBox(10,
                selectedLabel, sizeBox, sweetBox, toppingBox, quantityBox,
                addButton, cartTitle, cartList, cartButtons,
                subtotalLabel, discountLabel, totalLabel,
                paymentBox, messageLabel);
        panel.setPadding(new Insets(16, 18, 16, 6));
        panel.setPrefWidth(318);
        panel.getStyleClass().add("order-panel");
        return panel;
    }

    /** 選一杯飲料，右邊顯示名稱，並把選項重置。 */
    private void selectDrink(Drink drink) {
        selectedDrink = drink;
        selectedLabel.setText("已選：" + drink.getName()
                + "（中杯 $" + drink.getPrice() + "）");
        mediumRadio.setSelected(true);
        pearlCheck.setSelected(false);
        puddingCheck.setSelected(false);
        coconutCheck.setSelected(false);
        quantityField.setText("1");
        showMessage("");
    }

    /** 按 + / - 調整數量，數量欄打錯字就先回到 1。 */
    private void changeQuantity(int delta) {
        int quantity;
        try {
            quantity = Integer.parseInt(quantityField.getText().trim());
        } catch (NumberFormatException ex) {
            quantity = 1;
        }
        quantity = Math.max(1, Math.min(99, quantity + delta));
        quantityField.setText(String.valueOf(quantity));
    }

    /** 把目前選的飲料和選項加入購物車。 */
    private void addToCart() {
        int quantity;
        try {
            quantity = Integer.parseInt(quantityField.getText().trim());
        } catch (NumberFormatException ex) {
            // 數量打成文字時顯示提醒，程式不能當掉
            showMessage("數量要輸入數字，例如 1、2、3。");
            return;
        }
        if (quantity < 1 || quantity > 99) {
            showMessage("數量要在 1 到 99 之間。");
            return;
        }

        List<String> toppings = new ArrayList<>();
        if (pearlCheck.isSelected()) {
            toppings.add("珍珠");
        }
        if (puddingCheck.isSelected()) {
            toppings.add("布丁");
        }
        if (coconutCheck.isSelected()) {
            toppings.add("椰果");
        }

        OrderItem item = new OrderItem(selectedDrink, largeRadio.isSelected(),
                sweetnessBox.getValue(), iceBox.getValue(), toppings, quantity);
        cart.add(item);
        updateTotals();
        showMessage("已加入：" + item);
    }

    /** 刪除購物車裡選取的那一筆。 */
    private void deleteSelected() {
        OrderItem item = cartList.getSelectionModel().getSelectedItem();
        if (item == null) {
            showMessage("先在購物車裡點選要刪除的項目。");
            return;
        }
        cart.remove(item);
        updateTotals();
        showMessage("已刪除：" + item);
    }

    /** 小計：購物車每一筆加起來。 */
    private int subtotal() {
        int sum = 0;
        for (OrderItem item : cart) {
            sum += item.subtotal();
        }
        return sum;
    }

    /** 折扣：滿 300 元打 9 折，折掉的金額。 */
    private int discount() {
        int sum = subtotal();
        return sum >= 300 ? sum / 10 : 0;
    }

    /** 更新小計、折扣、總計三個標籤。 */
    private void updateTotals() {
        subtotalLabel.setText("小計：$" + subtotal());
        discountLabel.setText("折扣：-$" + discount()
                + (subtotal() >= 300 ? "（滿 300 打 9 折）" : ""));
        totalLabel.setText("總計：$" + (subtotal() - discount()));
    }

    /** 結帳：檢查付款金額，算找零，成功就清空購物車。 */
    private void checkout() {
        if (cart.isEmpty()) {
            showMessage("購物車是空的，先選一杯飲料吧。");
            return;
        }
        int payment;
        try {
            payment = Integer.parseInt(paymentField.getText().trim());
        } catch (NumberFormatException ex) {
            // 付款金額打成文字時顯示提醒，程式不能當掉
            showMessage("付款金額要輸入數字，例如 100、500。");
            return;
        }
        int total = subtotal() - discount();
        if (payment < total) {
            showMessage("付款金額不夠，還差 $" + (total - payment) + "。");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("結帳完成");
        alert.setHeaderText("謝謝光臨小巫手搖飲！");
        alert.setContentText("總計 $" + total + "，收您 $" + payment
                + "，找零 $" + (payment - total) + "。\n請稍候，飲料製作中。");
        alert.showAndWait();

        cart.clear();
        paymentField.clear();
        updateTotals();
        showMessage("結帳完成，歡迎再來。");
    }

    /** 在右下角顯示訊息（提醒或操作結果）。 */
    private void showMessage(String text) {
        messageLabel.setText(text);
    }

    /** 從 resources/images 讀圖片。 */
    private Image loadImage(String fileName) {
        return new Image(getClass().getResourceAsStream("/images/" + fileName));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
