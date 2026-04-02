class EbayRunner {

    public static void main(String[] args) {

        Ebay obj1 = new Ebay("Digital Camera", "PhotoWorld", 25000);
        obj1.display();

        Ebay obj2 = new Ebay("Gaming Console", "GameZone", 32000);
        obj2.display();

        Ebay obj3 = new Ebay("Wireless Mouse", "TechStore", 799);
        obj3.display();

        Ebay obj4 = new Ebay("Leather Jacket", "FashionHub", 2999);
        obj4.display();

        Ebay obj5 = new Ebay("Bluetooth Earbuds", "SoundWorld", 1499);
        obj5.display();

        Ebay obj6 = new Ebay("Study Table", "FurnitureMart", 4500);
        obj6.display();

        Ebay obj7 = new Ebay("LED Monitor", "ScreenTech", 12000);
        obj7.display();
    }
}