class Fan {

    static boolean isFanOn = false;
    static int maxSpeed = 5;
    static int minSpeed = 0;
    static int currentSpeed = 2;

    static void checkFanOnOrOff() {
        if (isFanOn == false) {
            System.out.println("Checking : Fan is OFF");
        } else {
            System.out.println("Checking : Fan is ON");
        }
    }

    static void turnOnFan() {
        System.out.println("Turning ON the Fan");
        isFanOn = true;
    }

    static int getCurrentSpeed() {
        return currentSpeed;
    }
}