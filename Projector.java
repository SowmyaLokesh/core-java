class Projector {

    public static void main(String[] args) {

        System.out.println("Epson Projector");
        addFeatures();

        int classroom = 5;
        int hall = 2;
        boolean hd = true;

        showUsage(classroom, hall, hd);

        int price = getPrice();
        System.out.println(price);
    }

    static void addFeatures() {
        System.out.println("HD projection");
        System.out.println("Long lamp life");
        System.out.println("************************");
    }

    static void showUsage(int c, int h, boolean hd) {
        int total = c + h;
        System.out.println("Total projectors used: " + total);
        System.out.println("HD Support: " + hd);
        System.out.println("************************");
    }

    static int getPrice() {
        return 40000;
    }
}