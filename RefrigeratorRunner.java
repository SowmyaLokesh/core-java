class RefrigeratorRunner {
    public static void main(String[] args) {

        Refrigerator.checkFridge();
        Refrigerator.turnOnFridge();
        Refrigerator.checkFridge();

        int t = Refrigerator.getTemperature();
        System.out.println("Temperature: " + t);
    }
}