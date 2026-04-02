class FanRunner1 {

    public static void main(String[] args) {

        System.out.println("Checking fan status");
        Fan.checkFanIsOnOrOff();

        Fan.turnOnFan();

        System.out.println("Checking fan status again");
        Fan.checkFanIsOnOrOff();

        int speed = Fan.getSpeedLevel();
        System.out.println("Current speed level is: " + speed);

        System.out.println("Increase: " + Fan.increaseSpeed());
        System.out.println("Increase: " + Fan.increaseSpeed());
        System.out.println("Increase: " + Fan.increaseSpeed());
        System.out.println("Increase: " + Fan.increaseSpeed());
        System.out.println("Increase: " + Fan.increaseSpeed());

        System.out.println("Decrease: " + Fan.decreaseSpeed());
        System.out.println("Decrease: " + Fan.decreaseSpeed());
        System.out.println("Decrease: " + Fan.decreaseSpeed());
        System.out.println("Decrease: " + Fan.decreaseSpeed());
        System.out.println("Decrease: " + Fan.decreaseSpeed());
    }
}