class HelperBot {

    static void addMarks(int sub1, int sub2) {
        System.out.println("ok man i will add");
        int total = sub1 + sub2;
        System.out.println(total);

        if(total >= 90){
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
    }

    static int getMoviePrice() {
        System.out.println("yes wait for 1min");
        System.out.println("yes i found the price i am passing");
        return 550;
    }

    static void ticketPrice(int price, int tickets) {
        System.out.println("ok google assistant i want " + tickets + " movie tickets");
        System.out.println("yesssss boss");
        int total = price * tickets;
        System.out.println(total);
    }

    public static void main(String[] args) {

        System.out.println("Hi Google Assistant");
        System.out.println("hi this is Google Assistant.......");
        System.out.println("hi Google Assistant i have two subject marks u need add and print");

        int subject1 = 90;
        int subject2 = 99;

        addMarks(subject1, subject2);

        System.out.println("hi Google Assistant what is the price for toxic movie");

        int price = getMoviePrice();
        System.out.println(price);

        ticketPrice(price, 5);
    }
}