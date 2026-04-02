class Laptop {

    static boolean isLaptopOn = false;
    static int battery = 80;

    static void checkLaptop() {
        if(isLaptopOn == false) {
            System.out.println("Laptop is OFF");
        } else {
            System.out.println("Laptop is ON");
        }
    }

    static void turnOnLaptop() {
        System.out.println("Turning ON Laptop");
        isLaptopOn = true;
    }

    static int getBattery() {
        return battery;
    }
}


