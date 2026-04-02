class Building {

    public static void main(String[] args) {

        System.out.println("COMMERCIAL BUILDING");
        addDetails();
        System.out.println("Employees from different floors");

        long floor1 = 100L;
        long floor2 = 150L;
        boolean hasLift = true;

        addEmployees(floor1, floor2, hasLift);

        int totalFloors = getTotalFloors();
        System.out.println(totalFloors);
        System.out.println("************************");
    }

    static void addDetails() {
        System.out.println("Modern infrastructure");
        System.out.println("24/7 Security available");
        System.out.println