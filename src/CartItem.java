public class CartItem {

    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    // Getter Methods
    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    // Update Quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Calculate Subtotal
    public double getSubtotal() {

        return product.getFinalPrice() * quantity;
    }
}
