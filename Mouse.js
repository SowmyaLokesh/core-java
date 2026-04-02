class Mouse {

    public static void main(String[] args) {

        System.out.println("Dell Mouse");
        addFeatures();

        int lab = 15;
        int office = 10;
        boolean wireless = true;

        showUsage(lab, office, wireless);

        int price = getPrice();
        System.out.println(price);
    }

    static void addFeatures() {
        System.out.println("Smooth cursor movement");
        System.out.println("Comfortable design");
        System.out.println("************************");
    }

    static void showUsage(int l, int o, boolean wireless) {
        int total = l + o;
        System.out.println("Total mouse used: " + total);
        System.out.println("Wireless: " + wireless);
        System.out.println("************************");
    }

    static int getPrice() {
        return 800;
    }
}