import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {
    private final Map<Product, Integer> items = new LinkedHashMap<>();

    public void add(Product product, int quantity) {
        if (product == null || quantity <= 0) return;
        items.merge(product, quantity, Integer::sum);
    }

    public void remove(Product product) {
        items.remove(product);
    }

    public double getTotal() {
        return items.entrySet().stream()
                .mapToDouble(e -> e.getKey().getPrice() * e.getValue())
                .sum();
    }

    public double checkout() {
        double total = getTotal();
        items.clear();
        return total;
    }

    public boolean isEmpty() { return items.isEmpty(); }

    @Override
    public String toString() {
        if (items.isEmpty()) return "Cart is empty.";
        StringBuilder sb = new StringBuilder();
        items.forEach((p, q) -> sb.append(p.getName()).append(" x").append(q)
                .append(" = $").append(String.format("%.2f", p.getPrice() * q)).append("\n"));
        sb.append("Total: $").append(String.format("%.2f", getTotal()));
        return sb.toString();
    }
}