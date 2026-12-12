public class Product {

    int productId;
    int brand;
    int category;
    double price;
    int size;
    int discount;
    float rating;
    boolean stock;

    Product(int productId, int brand, int category, double price, int size, int discount, float rating, boolean stock) {

        this.productId = productId;
        this.brand = brand;
        this.category = category;
        this.price = price;
        this.size = size;
        this.discount = discount;
        this.rating = rating;
        this.stock = stock;
    }

    void display() {

        System.out.println("----------------------------");
        System.out.println("Product ID : " + productId);
        System.out.println("Brand      : " + brand);
        System.out.println("Category   : " + category);
        System.out.println("Price      : Rs. " + price);
        System.out.println("Size       : " + size);
        System.out.println("Discount   : " + discount + "%");
        System.out.println("Rating     : " + rating);
        System.out.println("In Stock   : " + stock);
        System.out.println("----------------------------");
    }
}

