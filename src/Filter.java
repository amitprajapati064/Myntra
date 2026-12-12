class Filter {

    Product[] products;

    Filter(Product[] products) {
        this.products = products;
    }

    //Filter by Maximum Price
    int filter(double maxPrice) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].price <= maxPrice) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //Filter by Minimum and Maximum Price
    int filter(int minPrice, int maxPrice) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].price >= minPrice && products[i].price <= maxPrice) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //Filter by Brand and Maximum Price
    int filter(int brand, double maxPrice) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].brand == brand && products[i].price <= maxPrice) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //Filter by Brand, Size and Category
    int filter(int brand, int size, int category) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].brand == brand && products[i].size == size && products[i].category == category) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //Filter by Maximum Price and Minimum Discount
    int filter(double maxPrice, int minDiscount) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].price <= maxPrice && products[i].discount >= minDiscount) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //Filter by Minimum Rating and Minimum Price
    int filter(float minRating, int minPrice) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].rating >= minRating &&
                    products[i].price >= minPrice) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //Filter by Stock Availability
    int filter(boolean availability) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].stock == availability) {

                products[i].display();
                count++;
            }
        }

        return count;
    }
}