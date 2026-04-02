class Mixer {

    static boolean isMixerOn = false;
    static int speed = 3;

    static void checkMixer() {
        if(isMixerOn == false) {
            System.out.println("Mixer is OFF");
        } else {
            System.out.println("Mixer is ON");
        }
    }

    static void turnOnMixer() {
        System.out.println("Turning ON Mixer");
        isMixerOn = true;
    }

    static int getSpeed() {
        return speed;
    }
}


