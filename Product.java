class Product {

    String productName;
    String category;
    int price;
    int quantity;
    String brand;

    public Product(String productName, String category) {
        this.productName = productName;
        this.category = category;

        System.out.println("Product: " + productName + " belongs to " + category);
    }

    public Product(String productName, String category, int price, int quantity) {
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;

        System.out.println(productName + " belongs to " + category + " costing " + price + " with quantity " + quantity);
    }

    public Product(String productName, String category, String brand) {
        this.productName = productName;
        this.category = category;
        this.brand = brand;

        System.out.println(productName + " belongs to " + category + " from brand " + brand);
    }
}