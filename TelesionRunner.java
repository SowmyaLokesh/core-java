class TelevisionRunner {
    public static void main(String[] args) {

        Television.checkTv();
        Television.turnOnTv();
        Television.checkTv();

        int v = Television.getVolume();
        System.out.println("Volume: " + v);
    }
}