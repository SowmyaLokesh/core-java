class Speaker {

    static boolean isSpeakerOn = false;
    static int volume = 15;

    static void checkSpeaker() {
        if(isSpeakerOn == false) {
            System.out.println("Speaker is OFF");
        } else {
            System.out.println("Speaker is ON");
        }
    }

    static void turnOnSpeaker() {
        System.out.println("Turning ON Speaker");
        isSpeakerOn = true;
    }

    static int getVolume() {
        return volume;
    }
}


