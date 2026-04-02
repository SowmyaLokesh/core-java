class Snapdeal {

    String productTitle;
    String supplierName;
    int offerPrice;

    public Snapdeal() {
    }

    public Snapdeal(String productTitle, String supplierName, int offerPrice) {
        this.productTitle = productTitle;
        this.supplierName = supplierName;
        this.offerPrice = offerPrice;
    }

    public void display() {
        System.out.println(productTitle);
        System.out.println(supplierName);
        System.out.println(offerPrice);
        System.out.println("----------------------");
    }
}