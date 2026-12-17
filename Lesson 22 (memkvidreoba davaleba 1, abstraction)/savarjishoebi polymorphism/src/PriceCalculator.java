public class PriceCalculator {
    public double finalPrice(double price) {
        return price;
    }

    public double finalPrice(double price, int discountPercent) {
        return price - price * discountPercent / 100;
    }

    public double finalPrice(double price, int discountPercent, boolean isMember) {
        double result = finalPrice(price, discountPercent);
        if (isMember) {
            result -= 5;
        }
        if (result < 0) {
            result = 0;
        }

        return result;
    }
}