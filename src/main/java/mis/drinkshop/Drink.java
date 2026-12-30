package mis.drinkshop;

/**
 * 一項飲料商品。
 * 保存飲料的名稱、價格、圖片檔名和簡單介紹，
 * 作法和上課點餐系統的 Food 類別一樣。
 */
public class Drink {

    private final String name;       // 飲料名稱
    private final int price;         // 中杯價格（元）
    private final String imageFile;  // 圖片檔名，放在 resources/images 裡
    private final String intro;      // 一句話介紹

    public Drink(String name, int price, String imageFile, String intro) {
        this.name = name;
        this.price = price;
        this.imageFile = imageFile;
        this.intro = intro;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public String getImageFile() {
        return imageFile;
    }

    public String getIntro() {
        return intro;
    }
}
