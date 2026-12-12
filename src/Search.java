public class Search {

    Product[] products;

    Search(Product[] products) {
        this.products = products;
    }

    //Search by Product ID
    int search(int productId) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].productId == productId) {

                products[i].display();
                count++;
            }
        }

        return count; //No. of products
    }

    //Search by Brand and Maximum Price
    int search(int brand, double maxPrice) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].brand == brand && products[i].price <= maxPrice) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //Search by Brand and Category
    int search(int brand, int category) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].brand == brand && products[i].category == category) {

                products[i].display();
                count++;
            }
        }

        return count;
    }

    //Search by Brand, Category and Size
    int search(int brand, int category, int size) {

        int count = 0;

        for (int i = 0; i < products.length; i++) {

            if (products[i].brand == brand && products[i].category == category && products[i].size == size) {

                products[i].display();
                count++;
            }
        }

        return count;
    }
}