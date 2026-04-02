class AirConditioner {

    public static void main(String[] args) {

        System.out.println("LG Air Conditioner");
        addFeatures();

        int room1 = 10;
        int room2 = 8;
        boolean inverter = true;

        showCooling(room1, room2, inverter);

        int price = getPrice();
        System.out.println(price);
    }

    static void addFeatures() {
        System.out.println("Fast cooling technology");
        System.out.println("Energy saving mode");
        System.out.println("************************");
    }

    static void showCooling(int r1, int r2, boolean inverter) {
        int total = r1 + r2;
        System.out.println("Total rooms cooled: " + total);
        System.out.println("Inverter AC: " + inverter);
        System.out.println("************************");
    }

    static int getPrice() {
        return 45000;
    }
}