class Router {

    public static void main(String[] args) {

        System.out.println("TP-Link Router");
        addFeatures();

        int home = 5;
        int office = 10;
        boolean dualBand = true;

        showConnections(home, office, dualBand);

        int price = getPrice();
        System.out.println(price);
    }

    static void addFeatures() {
        System.out.println("High speed internet");
        System.out.println("Secure network connection");
        System.out.println("************************");
    }

    static void showConnections(int h, int o, boolean dualBand) {
        int total = h + o;
        System.out.println("Total connections: " + total);
        System.out.println("Dual Band Support: " + dualBand);
        System.out.println("************************");
    }

    static int getPrice() {
        return 3500;
    }
}