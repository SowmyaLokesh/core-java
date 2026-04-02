class Bike {

    public static void main(String[] args) {

        System.out.println("Yamaha Bike");
        addFeatures();

        int city = 50;
        int highway = 60;
        boolean abs = true;

        showMileage(city, highway, abs);

        int price = getPrice();
        System.out.println(price);
    }

    static void addFeatures() {
        System.out.println("Sporty design");
        System.out.println("LED headlight");
        System.out.println("************************");
    }

    static void showMileage(int c, int h, boolean abs) {
        int total = c + h;
        System.out.println("Total mileage value: " + total);
        System.out.println("ABS Available: " + abs);
        System.out.println("************************");
    }

    static int getPrice() {
        return 150000;
    }
}