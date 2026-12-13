
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Cart {

    private ArrayList<CartItem> items;

    // Constructor
    public Cart() {
        items = new ArrayList<>();
    }

    // Add Product to Cart
    public void addToCart(Product product, int quantity) {

        // Validate quantity
        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }

        // Check whether product already exists
        for (CartItem item : items) {

            if (item.getProduct().getProductId().equalsIgnoreCase(product.getProductId())) {

                int updatedQuantity = item.getQuantity() + quantity;

                // Check available stock
                if (updatedQuantity > product.getStockQuantity()) {
                    System.out.println("Insufficient stock available.");
                    return;
                }

                // Update existing quantity
                item.setQuantity(updatedQuantity);

                System.out.println("Cart quantity updated successfully!");
                return;
            }
        }

        // Check stock for a new product
        if (quantity > product.getStockQuantity()) {
            System.out.println("Insufficient stock available.");
            return;
        }

        // Add new product
        CartItem item = new CartItem(product, quantity);
        items.add(item);

        System.out.println("Product added to cart successfully!");
    }

    // Remove Product from Cart
    public void removeFromCart(String productId) {

        Iterator<CartItem> iterator = items.iterator();

        while (iterator.hasNext()) {

            CartItem item = iterator.next();

            if (item.getProduct().getProductId().equalsIgnoreCase(productId)) {

                iterator.remove();

                System.out.println("Product removed from cart successfully!");
                return;
            }
        }

        System.out.println("Product not found in cart.");
    }

    // View Cart
    public void viewCart() {

        // Check whether cart is empty
        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("\n========== YOUR SHOPPING CART ==========");

        for (CartItem item : items) {

            Product product = item.getProduct();

            System.out.println("----------------------------------------");
            System.out.println("Product ID   : " + product.getProductId());
            System.out.println("Product Name : " + product.getProductName());
            System.out.println("Brand        : " + product.getBrand());
            System.out.println("Price        : Rs. " + product.getPrice());
            System.out.println("Discount     : " + product.getDiscount() + "%");
            System.out.println("Quantity     : " + item.getQuantity());
            System.out.println("Subtotal     : Rs. " + item.getSubtotal());
        }

        System.out.println("----------------------------------------");
        System.out.println("Grand Total  : Rs. " + getCartTotal());
        System.out.println("========================================");
    }

    // Calculate Cart Total
    public double getCartTotal() {

        double total = 0;

        for (CartItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    // Update Product Quantity
    public void updateQuantity(String productId, int newQuantity) {

        // Validate quantity
        if (newQuantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }

        // Find product in cart
        for (CartItem item : items) {

            if (item.getProduct().getProductId().equalsIgnoreCase(productId)) {

                // Check available stock
                if (newQuantity > item.getProduct().getStockQuantity()) {
                    System.out.println("Insufficient stock available.");
                    return;
                }

                // Update quantity
                item.setQuantity(newQuantity);

                System.out.println("Cart quantity updated successfully!");
                return;
            }
        }

        System.out.println("Product not found in cart.");

    }

    // Checkout
    public void checkout(Scanner sc) {

        // Check whether cart is empty
        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        // Display order summary
        viewCart();

        System.out.println("\n========== ORDER CONFIRMATION ==========");
        System.out.println("Total Amount: Rs. " + getCartTotal());

        System.out.print("Confirm Order? (Y/N): ");
        String confirmation = sc.next();

        if (confirmation.equalsIgnoreCase("Y")) {

            // Validate stock for all products first
            for (CartItem item : items) {

                if (item.getQuantity() > item.getProduct().getStockQuantity()) {

                    System.out.println("Insufficient stock for: " + item.getProduct().getProductName());

                    System.out.println("Order could not be placed.");
                    return;
                }
            }

            // Deduct stock
            for (CartItem item : items) {

                item.getProduct().reduceStock(item.getQuantity());
            }

            System.out.println("\nOrder placed successfully!");
            System.out.println("Amount Paid: Rs. " + getCartTotal());

            // Clear cart after successful order
            items.clear();

            System.out.println("Shopping cart cleared.");

        } else {

            System.out.println("Order cancelled.");
        }
    }
}
