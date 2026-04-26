import java.util.*;

class OrderManager {
    private Map<String, Double> menu;
    private Map<String, Integer> order;

    public OrderManager(Map<String, Double> menu) {
        this.menu = menu;
        this.order = new HashMap<>();
    }

    public void addItem(String name, int quantity) {
        order.put(name, order.getOrDefault(name, 0) + quantity);
    }

    public double calculateTotal() {
        double total = 0;

        for (String item : order.keySet()) {
            total += menu.get(item) * order.get(item);
        }

        return total;
    }

    public Map<String, Integer> getOrder() {
        return order;
    }
}