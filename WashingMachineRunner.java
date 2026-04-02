
class WashingMachineRunner {
    public static void main(String[] args) {

        WashingMachine.checkMachine();
        WashingMachine.turnOnMachine();
        WashingMachine.checkMachine();

        int t = WashingMachine.getWashTime();
        System.out.println("Wash Time: " + t);
    }
}