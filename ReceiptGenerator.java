import java.util.Map;

class ReceiptGenerator {
    public void printReceipt(Map<String, Integer> order, double total) {
        System.out.println("ЧЕК:");

        for (String item : order.keySet()) {
            System.out.println(item + " x" + order.get(item));
        }

        System.out.println("Сума: " + total);
    }
}