class Microwave {

    public static void main(String[] args) {

        System.out.println("IFB Microwave Oven");
        addFeatures();

        int veg = 6;
        int nonveg = 4;
        boolean grill = true;

        showCooking(veg, nonveg, grill);

        int price = getPrice();
        System.out.println(price);
    }

    static void addFeatures() {
        System.out.println("Fast cooking");
        System.out.println("Auto cook menu");
        System.out.println("************************");
    }

    static void showCooking(int v, int n, boolean grill) {
        int total = v + n;
        System.out.println("Total dishes cooked: " + total);
        System.out.println("Grill option: " + grill);
        System.out.println("************************");
    }

    static int getPrice() {
        return 15000;
    }
}