class WashingMachinee {

    static boolean isMachineOn = false;
    static int washTime = 30;

    static void checkMachine() {
        if(isMachineOn == false) {
            System.out.println("Machine is OFF");
        } else {
            System.out.println("Machine is ON");
        }
    }

    static void turnOnMachine() {
        System.out.println("Turning ON Washing Machine");
        isMachineOn = true;
    }

    static int getWashTime() {
        return washTime;
    }
}


