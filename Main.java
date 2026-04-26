import java.util.*;

public class Main {
    public static void main(String[] args) {

        Map<String, Double> menu = new HashMap<>();
        menu.put("Кава", 50.0);
        menu.put("Чай", 30.0);
        menu.put("Торт", 70.0);

        OrderManager orderManager = new OrderManager(menu);
        orderManager.addItem("Кава", 2);
        orderManager.addItem("Торт", 3);

        double total = orderManager.calculateTotal();

        DiscountStrategy discount = new PercentageDiscount();
        DiscountCalculator calculator = new DiscountCalculator(discount);

        double finalTotal = calculator.apply(total);

        ReceiptGenerator receipt = new ReceiptGenerator();
        receipt.printReceipt(orderManager.getOrder(), finalTotal);
    }
}