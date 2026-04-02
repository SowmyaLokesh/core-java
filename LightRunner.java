class LightRunner {
    public static void main(String[] args) {

        Light.checkLight();
        Light.turnOnLight();
        Light.checkLight();

        int b = Light.getBrightness();
        System.out.println("Brightness: " + b);
    }
}