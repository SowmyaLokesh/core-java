class ATMCardRunner {

    public static void main(String[] args) {

        ATMCard card1 = new ATMCard();
        System.out.println("Created object for card1");

        card1.cardHolderName = "Sowmya";
        card1.cardNumber = "1234 5678 9012 3456";
        card1.bankName = "SBI";
        card1.pin = 1234;

        ATMCard card2 = new ATMCard();
        System.out.println("Created object for card2");

        card2.cardHolderName = "Rahul";
        card2.cardNumber = "9876 5432 1098 7654";
        card2.bankName = "HDFC";
        card2.pin = 5678;

        ATMCard card3 = new ATMCard();
        System.out.println("Created object for card3");

        card3.cardHolderName = "Anjali";
        card3.cardNumber = "4567 8901 2345 6789";
        card3.bankName = "ICICI";
        card3.pin = 1111;

        // Print card1 details
        System.out.println("Card1 Holder Name = " + card1.cardHolderName);
        System.out.println("Card1 Number = " + card1.cardNumber);
        System.out.println("Card1 Bank Name = " + card1.bankName);
        System.out.println("Card1 PIN = " + card1.pin);

        // Print card2 details
        System.out.println("Card2 Holder Name = " + card2.cardHolderName);
        System.out.println("Card2 Number = " + card2.cardNumber);
        System.out.println("Card2 Bank Name = " + card2.bankName);
        System.out.println("Card2 PIN = " + card2.pin);

        // Print card3 details
        System.out.println("Card3 Holder Name = " + card3.cardHolderName);
        System.out.println("Card3 Number = " + card3.cardNumber);
        System.out.println("Card3 Bank Name = " + card3.bankName);
        System.out.println("Card3 PIN = " + card3.pin);
    }
}