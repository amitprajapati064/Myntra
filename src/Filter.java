
public class Filter {

    private final Product[] products;

    public Filter(Product[] products) {
        this.products = products;
    }

    //==================================================================================================================
    // Filter by Maximum Price
    //==================================================================================================================

    int filter(double maxPrice) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getPrice() <= maxPrice) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Filter by Price Range
    //==================================================================================================================

    int filter(int minPrice, int maxPrice) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getPrice() >= minPrice && products[i].getPrice() <= maxPrice) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Filter by Brand and Maximum Price
    //==================================================================================================================

    int filter(Brand brand, double maxPrice) {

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
    // Filter by Brand, Size and Category
    //==================================================================================================================

    int filter(Brand brand, Size size, Category category) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getBrand() == brand && products[i].getSize() == size && products[i].getCategory() == category) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Filter by Maximum Price and Minimum Discount
    //==================================================================================================================

    int filter(double maxPrice, int minDiscount) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getPrice() <= maxPrice && products[i].getDiscount() >= minDiscount) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Filter by Minimum Rating and Minimum Price
    //==================================================================================================================

    int filter(float minRating, int minPrice) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getRating() >= minRating && products[i].getPrice() >= minPrice) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Filter by Stock Availability
    //==================================================================================================================

    int filter(boolean availability) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].isInStock() == availability) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Filter by Brand
    //==================================================================================================================

    int filterByBrand(Brand brand) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getBrand() == brand) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Filter by Category
    //==================================================================================================================

    int filterByCategory(Category category) {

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
    // Filter by Size
    //==================================================================================================================

    int filterBySize(Size size) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getSize() == size) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //==================================================================================================================
    // Filter by Color
    //==================================================================================================================

    int filterByColor(String color) {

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
    // Filter by Minimum Rating
    //==================================================================================================================

    int filterByMinimumRating(float minRating) {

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
    // Filter by Minimum Discount
    //==================================================================================================================

    int filterByMinimumDiscount(int minDiscount) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].getDiscount() >= minDiscount) {

                products[i].display();
                count++;
            }
        }

        return count;
    }
}