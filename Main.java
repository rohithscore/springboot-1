public class Main {
    public static void main(String[] args) {
        Product apple = new Product("p1", "Apple", 0.50);
        Product orange = new Product("p2", "Orange", 0.80);

        Cart cart = new Cart();
        cart.add(apple, 3);
        cart.add(orange, 2);

        System.out.println("Cart contents:");
        System.out.println(cart);

        double total = cart.checkout();
        System.out.printf("Purchased. Total paid: $%.2f\n", total);

        System.out.println("Cart after purchase: " + (cart.isEmpty() ? "empty" : "not empty"));
    }
}