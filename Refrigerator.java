class Refrigerator {

    static boolean isFridgeOn = false;
    static int temperature = 4;

    static void checkFridge() {
        if(isFridgeOn == false) {
            System.out.println("Fridge is OFF");
        } else {
            System.out.println("Fridge is ON");
        }
    }

    static void turnOnFridge() {
        System.out.println("Turning ON Fridge");
        isFridgeOn = true;
    }

    static int getTemperature() {
        return temperature;
    }
}


