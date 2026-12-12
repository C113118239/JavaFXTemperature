package mis.javafxtemperature; // 請改成你 NetBeans 專案實際的 package 名稱

public class Temperature {
    private double celsius;

    // 設定攝氏溫度
    public void setCelsius(double c) {
        this.celsius = c;
    }

    // 轉換為華氏溫度：華氏 = 攝氏 × 9 ÷ 5 + 32
    public double toFahrenheit() {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    // 傳回體感建議：低於 15 度「冷」、15～27 度「舒適」、28 度以上「熱」
    public String suggest() {
        if (celsius < 15) {
            return "冷";
        } else if (celsius < 28) {
            return "舒適";
        } else {
            return "熱";
        }
    }
}