class NoDiscount implements DiscountStrategy {
    public double applyDiscount(double total) {
        return total;
    }
}

class PercentageDiscount implements DiscountStrategy {
    public double applyDiscount(double total) {
        return total > 200 ? total * 0.9 : total;
    }
}

class BuyOneGetOne implements DiscountStrategy {
    public double applyDiscount(double total) {
        return total * 0.5; // умовно
    }
}