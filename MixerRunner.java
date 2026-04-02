class MixerRunner {
    public static void main(String[] args) {

        Mixer.checkMixer();
        Mixer.turnOnMixer();
        Mixer.checkMixer();

        int s = Mixer.getSpeed();
        System.out.println("Speed: " + s);
    }
}
