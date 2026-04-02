class PanCardRunner {

    public static void main(String[] args) {

        PanCard person1 = new PanCard();
        System.out.println("Created object for person1");

        person1.name = "Sowmya";
        person1.panNumber = "ABCDE1234F";
        person1.dob = "10-05-2000";
        person1.gender = 'F';

        PanCard person2 = new PanCard();
        System.out.println("Created object for person2");

        person2.name = "Rahul";
        person2.panNumber = "PQRSX5678K";
        person2.dob = "15-08-2002";
        person2.gender = 'M';

        PanCard person3 = new PanCard();
        System.out.println("Created object for person3");

        person3.name = "Anjali";
        person3.panNumber = "LMNOP4321Z";
        person3.dob = "01-01-1999";
        person3.gender = 'F';

        // Print person1 details
        System.out.println("Person1 Name = " + person1.name);
        System.out.println("Person1 PAN Number = " + person1.panNumber);
        System.out.println("Person1 DOB = " + person1.dob);
        System.out.println("Person1 Gender = " + person1.gender);

        // Print person2 details
        System.out.println("Person2 Name = " + person2.name);
        System.out.println("Person2 PAN Number = " + person2.panNumber);
        System.out.println("Person2 DOB = " + person2.dob);
        System.out.println("Person2 Gender = " + person2.gender);

        // Print person3 details
        System.out.println("Person3 Name = " + person3.name);
        System.out.println("Person3 PAN Number = " + person3.panNumber);
        System.out.println("Person3 DOB = " + person3.dob);
        System.out.println("Person3 Gender = " + person3.gender);
    }
}