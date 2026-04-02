class Fans {

    public static void main(String[] args) {

        System.out.println("Usha Fan");
        addFeatures();

        int room1 = 2;
        int room2 = 3;
        boolean remote = false;

        showFans(room1, room2, remote);

        int price = getPrice();
        System.out.println(price);
    }

    static void addFeatures() {
        System.out.println("High speed motor");
        System.out.println("Low power consumption");
        System.out.println("************************");
    }

    static void showFans(int r1, int r2, boolean remote) {
        int total = r1 + r2;
        System.out.println("Total fans installed: " + total);
        System.out.println("Remote Control: " + remote);
        System.out.println("************************");
    }

    static int getPrice() {
        return 2500;
    }
}