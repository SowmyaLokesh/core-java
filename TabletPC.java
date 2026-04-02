class TabletPC {

    public static void main(String[] args) {

        System.out.println("Lenovo Tablet");
        addFeatures();

        int students = 40;
        int teachers = 10;
        boolean stylus = true;

        showUsage(students, teachers, stylus);

        int price = getPrice();
        System.out.println(price);
    }

    static void addFeatures() {
        System.out.println("Large touch screen");
        System.out.println("Supports online learning");
        System.out.println("************************");
    }

    static void showUsage(int s, int t, boolean stylus) {
        int total = s + t;
        System.out.println("Total tablets used: " + total);
        System.out.println("Stylus support: " + stylus);
        System.out.println("************************");
    }

    static int getPrice() {
        return 25000;
    }
}