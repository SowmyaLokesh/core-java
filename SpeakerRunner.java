class SpeakerRunner {
    public static void main(String[] args) {

        Speaker.checkSpeaker();
        Speaker.turnOnSpeaker();
        Speaker.checkSpeaker();

        int v = Speaker.getVolume();
        System.out.println("Volume: " + v);
    }
}