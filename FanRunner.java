class FanRunner {

    public static void main(String[] args) {

        // Check fan is ON or OFF
        Fan.checkFanOnOrOff();

        // Turn ON fan
        Fan.turnOnFan();

        // Check again
        Fan.checkFanOnOrOff();

        // Display current speed
        int speed = Fan.getCurrentSpeed();
        System.out.println("Current Speed : " + speed);
    }
}