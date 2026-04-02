class DrivingCheck {

    static String checkLicense(String name, int age) {

        String result = "Yes this person can drive";
        System.out.println("Yes I am checking the driving age");

        if (age >= 18) {

            System.out.println("Yes this person CAN drive Name of the person : " + name);
            System.out.println("Yes this person age is : " + age);
            return result;
        }

        System.out.println("No this person CAN NOT drive Name of the person : " + name);
        System.out.println("No this person age is LESS : " + age);

        return "This person can not drive";
    }

    public static void main(String[] args) {

        String output = checkLicense("Anil", 16);
        System.out.println(output);
    }
}