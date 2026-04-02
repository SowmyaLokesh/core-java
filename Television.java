class Television {

    static boolean isTvOn = false;
    static int volume = 10;

    static void checkTv() {
        if(isTvOn == false) {
            System.out.println("TV is OFF");
        } else {
            System.out.println("TV is ON");
        }
    }

    static void turnOnTv() {
        System.out.println("Turning ON TV");
        isTvOn = true;
    }

    static int getVolume() {
        return volume;
    }
}


