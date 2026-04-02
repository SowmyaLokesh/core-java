class WashingMachine {

    public static void main(String[] args) {

        System.out.println("Samsung Washing Machine");
        addFeatures();

        int load1 = 6;
        int load2 = 4;
        boolean dryer = true;

        showLoad(load1, load2, dryer);

        int price = getPrice();
        System.out.println(price);
    }

    static void addFeatures() {
        System.out.println("Quick wash feature");
        System.out.println("Low water consumption");
        System.out.println("************************");
    }

    static void showLoad(int l1, int l2, boolean dryer) {
        int total = l1 + l2;
        System.out.println("Total load capacity: " + total);
        System.out.println("Dryer Available: " + dryer);
        System.out.println("************************");
    }

    static int getPrice() {
        return 30000;
    }
}