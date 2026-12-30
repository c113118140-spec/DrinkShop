package mis.drinkshop;

import java.util.List;

/**
 * 購物車裡的一筆訂單項目。
 * 除了飲料本身，還記下大小杯、甜度、冰塊、加料和數量，
 * 並負責算這一筆的小計，計算不要全部寫在按鈕事件裡。
 */
public class OrderItem {

    public static final int LARGE_EXTRA = 10;    // 大杯加 10 元
    public static final int TOPPING_PRICE = 10;  // 每種加料加 10 元

    private final Drink drink;
    private final boolean large;          // true 是大杯，false 是中杯
    private final String sweetness;       // 甜度，例如「半糖」
    private final String ice;             // 冰塊，例如「少冰」
    private final List<String> toppings;  // 加料清單，例如 [珍珠, 布丁]
    private final int quantity;           // 數量

    public OrderItem(Drink drink, boolean large, String sweetness, String ice,
                     List<String> toppings, int quantity) {
        this.drink = drink;
        this.large = large;
        this.sweetness = sweetness;
        this.ice = ice;
        this.toppings = toppings;
        this.quantity = quantity;
    }

    /** 一杯的單價：飲料價格 + 大杯加價 + 加料。 */
    public int unitPrice() {
        int price = drink.getPrice();
        if (large) {
            price += LARGE_EXTRA;
        }
        price += toppings.size() * TOPPING_PRICE;
        return price;
    }

    /** 這一筆的小計：單價乘上數量。 */
    public int subtotal() {
        return unitPrice() * quantity;
    }

    /** 顯示在購物車清單裡的文字。 */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(drink.getName());
        sb.append(large ? "（大）" : "（中）");
        sb.append(" ").append(sweetness).append("/").append(ice);
        if (!toppings.isEmpty()) {
            sb.append(" +").append(String.join("、", toppings));
        }
        sb.append(" x").append(quantity);
        sb.append("  $").append(subtotal());
        return sb.toString();
    }
}
