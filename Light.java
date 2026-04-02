class Light {

    static boolean isLightOn = false;
    static int brightness = 5;

    static void checkLight() {
        if(isLightOn == false) {
            System.out.println("Light is OFF");
        } else {
            System.out.println("Light is ON");
        }
    }

    static void turnOnLight() {
        System.out.println("Turning ON Light");
        isLightOn = true;
    }

    static int getBrightness() {
        return brightness;
    }
}



