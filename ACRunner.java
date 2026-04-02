class ACRunner {

    public static void main(String[] args) {

        AirConditioner.checkACIsOnOrOff();

        AirConditioner.turnOnAC();

        AirConditioner.checkACIsOnOrOff();

        int temp = AirConditioner.getCurrentTemperature();
        System.out.println("Current Temperature is: " + temp);

        System.out.println("INCREASE TEMPERATURE");
        System.out.println("***********" + AirConditioner.incTemperature());
        System.out.println("***********" + AirConditioner.incTemperature());

        System.out.println("DECREASE TEMPERATURE");
        System.out.println("***********" + AirConditioner.decTemperature());
        System.out.println("***********" + AirConditioner.decTemperature());
    }
}