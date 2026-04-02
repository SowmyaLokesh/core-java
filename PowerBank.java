class PowerBank {

    public static void main(String[] args) {

        System.out.println("Mi Power Bank");
        addFeatures();

        int mobile = 15;
        int tablet = 5;
        boolean fastCharge = true;

        showCharging(mobile, tablet, fastCharge);

        int price = getPrice();
        System.out.println(price);
    }

    static void addFeatures() {
        System.out.println("High battery capacity");
        System.out.println("Fast charging support");
        System.out.println("************************");
    }

    static void showCharging(int m, int t, boolean fastCharge) {
        int total = m + t;
        System.out.println("Total devices charged: " + total);
        System.out.println("Fast Charge: " + fastCharge);
        System.out.println("************************");
    }

    static int getPrice() {
        return 2500;
    }
}