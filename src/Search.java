public class Search {

    private final Product[] products;

    public Search(Product[] products) {
        this.products = products;
    }

    //==================================================================================================================
    // Search by Product ID
    //==================================================================================================================

    int searchByProductId(String productId) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getProductId().equalsIgnoreCase(productId)) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Search by Brand and Maximum Price
    //==================================================================================================================

    int searchByBrandAndMaxPrice(Brand brand, double maxPrice) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getBrand() == brand && products[i].getPrice() <= maxPrice) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Search by Brand and Category
    //==================================================================================================================

    int searchByBrandAndCategory(Brand brand, Category category) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getBrand() == brand && products[i].getCategory() == category) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Search by Brand, Category and Size
    //==================================================================================================================

    int searchByBrandCategoryAndSize(Brand brand, Category category, Size size) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getBrand() == brand && products[i].getCategory() == category && products[i].getSize() == size) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Search by Product Name
    //==================================================================================================================

    int searchByProductName(String productName) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getProductName().equalsIgnoreCase(productName)) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Search by Keyword in Product Name or Description
    //==================================================================================================================

    int searchByKeyword(String keyword) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getProductName().toLowerCase().contains(keyword.toLowerCase()) || products[i].getDescription().toLowerCase().contains(keyword.toLowerCase())) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Search by Color
    //==================================================================================================================

    int searchByColor(String color) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getColor().equalsIgnoreCase(color)) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Search by Category
    //==================================================================================================================

    int searchByCategory(Category category) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getCategory() == category) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Search by Minimum Rating
    //==================================================================================================================

    int searchByMinimumRating(float minRating) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getRating() >= minRating) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Search by Brand and Color
    //==================================================================================================================

    int searchByBrandAndColor(Brand brand, String color) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getBrand() == brand && products[i].getColor().equalsIgnoreCase(color)) {

                products[i].display();
                count++;
            }
        }

        return count;
    }
}
