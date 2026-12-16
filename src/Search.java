import java.util.ArrayList;

public class Search {

    private final Product[] products;

    public Search(Product[] products) {
        this.products = products;
    }

    //==================================================================================================================
    // Search by Product ID
    //==================================================================================================================

    Product[] searchByProductId(String productId) {

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getProductId().equalsIgnoreCase(productId)) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Brand and Maximum Price
    //==================================================================================================================

    Product[] searchByBrandAndMaxPrice(Brand brand, double maxPrice) {

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getBrand() == brand &&
                    product.getPrice() <= maxPrice) {

                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Brand and Category
    //==================================================================================================================

    Product[] searchByBrandAndCategory(Brand brand, Category category) {

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getBrand() == brand && product.getCategory() == category) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Brand, Category and Size
    //==================================================================================================================

    Product[] searchByBrandCategoryAndSize(Brand brand, Category category, Size size) {

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getBrand() == brand &&
                    product.getCategory() == category &&
                    product.getSize() == size) {

                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Product Name
    //==================================================================================================================

    Product[] searchByProductName(String productName) {
        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getProductName().toLowerCase().contains(productName.toLowerCase())) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Keyword in Product Name or Description
    //==================================================================================================================

    Product[] searchByKeyword(String keyword) {

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getProductName().toLowerCase().contains(keyword.toLowerCase()) || product.getDescription().toLowerCase().contains(keyword.toLowerCase()) || product.getColor().equalsIgnoreCase(keyword)) {

                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Color
    //==================================================================================================================

    Product[] searchByColor(String color) {

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getColor().equalsIgnoreCase(color)) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Category
    //==================================================================================================================

    Product[] searchByCategory(Category category) {

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getCategory() == category) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Minimum Rating
    //==================================================================================================================

    Product[] searchByMinimumRating(float minRating) {

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getRating() >= minRating) {
                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }

    //==================================================================================================================
    // Search by Brand and Color
    //==================================================================================================================

    Product[] searchByBrandAndColor(Brand brand, String color) {

        ArrayList<Product> result = new ArrayList<>();

        for (Product product : products) {

            if (product.getBrand() == brand &&
                    product.getColor().equalsIgnoreCase(color)) {

                result.add(product);
            }
        }

        return result.toArray(new Product[0]);
    }
}
