class Charger {

    public static void main(String[] args) {

        System.out.println("Fast Mobile Charger");
        addFeatures();

        int samsung = 25;
        int iphone = 15;
        boolean fastCharge = true;

        showUsage(samsung, iphone, fastCharge);

        int price = getPrice();
        System.out.println(price);
    }

    static void addFeatures() {
        System.out.println("Fast charging support");
        System.out.println("Compact design");
        System.out.println("************************");
    }

    static void showUsage(int s, int i, boolean fastCharge) {
        int total = s + i;
        System.out.println("Total chargers used: " + total);
        System.out.println("Fast Charge: " + fastCharge);
        System.out.println("************************");
    }

    static int getPrice() {
        return 1200;
    }
}