class Ajio {
    String productName;
    String sellerName;
    int price;

    Ajio(String productName, String sellerName, int price) {
        this.productName = productName;
        this.sellerName = sellerName;
        this.price = price;
    }

    void display() {
        System.out.println("Product: " + productName);
        System.out.println("Seller: " + sellerName);
        System.out.println("Price: " + price);
        System.out.println("---------------------------");
    }
}

