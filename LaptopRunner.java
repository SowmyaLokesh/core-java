class LaptopRunner {
    public static void main(String[] args) {

        Laptop.checkLaptop();
        Laptop.turnOnLaptop();
        Laptop.checkLaptop();

        int b = Laptop.getBattery();
        System.out.println("Battery: " + b);
    }
}