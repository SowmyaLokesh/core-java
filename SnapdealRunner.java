class SnapdealRunner {
    public static void main(String[] args) {

        Snapdeal obj1 = new Snapdeal("LED TV 42 Inch", "ElectroMart", 18000);
        obj1.display();

        Snapdeal obj2 = new Snapdeal("Cotton Saree", "EthnicWear", 899);
        obj2.display();

        Snapdeal obj3 = new Snapdeal("Laptop Backpack", "UrbanBags", 699);
        obj3.display();

        Snapdeal obj4 = new Snapdeal("Mixer Grinder", "KitchenPro", 2500);
        obj4.display();

        Snapdeal obj5 = new Snapdeal("Bluetooth Speaker", "SoundHub", 1199);
        obj5.display();

        Snapdeal obj6 = new Snapdeal("Running Shoes", "FitZone", 1499);
        obj6.display();

        Snapdeal obj7 = new Snapdeal("Bed Sheets Set", "HomeStyle", 799);
        obj7.display();
    }
}