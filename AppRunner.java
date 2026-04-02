class AppRunner {

    public static void main(String[] args) {

        Facebook.companyName = "Meta";
        Facebook.appName = "Facebook";

        Facebook fb1 = new Facebook();
        fb1.personName = "Sowmya";
        fb1.email = "sowmya@gmail.com";
        fb1.phNo = "9876543210";
        fb1.dob = "10-08-2004";
        fb1.userName = "sowmya_01";
        fb1.password = "sowmya123";

        System.out.println("FB1 Company Name: " + Facebook.companyName);
        System.out.println("FB1 App Name: " + Facebook.appName);
        System.out.println("FB1 Person Name: " + fb1.personName);
        System.out.println("FB1 Email: " + fb1.email);
        System.out.println("FB1 Phone: " + fb1.phNo);
        System.out.println("FB1 DOB: " + fb1.dob);
        System.out.println("FB1 Username: " + fb1.userName);
        System.out.println("FB1 Password: " + fb1.password);

        System.out.println("--------------------------------");

        // Object 2
        Facebook fb2 = new Facebook();
        fb2.personName = "Karthi";
        fb2.email = "karthi@gmail.com";
        fb2.phNo = "9123456780";
        fb2.dob = "15-05-2003";
        fb2.userName = "karthi_99";
        fb2.password = "karthi123";

        System.out.println("FB2 Company Name: " + Facebook.companyName);
        System.out.println("FB2 App Name: " + Facebook.appName);
        System.out.println("FB2 Person Name: " + fb2.personName);
        System.out.println("FB2 Email: " + fb2.email);
        System.out.println("FB2 Phone: " + fb2.phNo);
        System.out.println("FB2 DOB: " + fb2.dob);
        System.out.println("FB2 Username: " + fb2.userName);
        System.out.println("FB2 Password: " + fb2.password);
    }
}