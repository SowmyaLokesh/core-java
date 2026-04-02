class Keyboard {

    public static void main(String[] args) {

        System.out.println("Logitech Keyboard");
        addFeatures();

        int office = 20;
        int home = 10;
        boolean wireless = true;

        showUsage(office, home, wireless);

        int price = getPrice();
        System.out.println(price);
    }

    static void addFeatures() {
        System.out.println("Silent typing");
        System.out.println("Ergonomic design");
        System.out.println("************************");
    }

    static void showUsage(int o, int h, boolean wireless) {
        int total = o + h;
        System.out.println("Total keyboards used: " + total);
        System.out.println("Wireless: " + wireless);
        System.out.println("************************");
    }

    static int getPrice() {
        return 2000;
    }
}