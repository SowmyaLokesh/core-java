class AmazonRunner {
    public static void main(String[] args) {

        Amazon obj1 = new Amazon("Mobile Phone", "ElectroMart", 15999);
        obj1.display();

        Amazon obj2 = new Amazon("Laptop", "TechWorld", 55000);
        obj2.display();

        Amazon obj3 = new Amazon("Backpack", "BagZone", 899);
        obj3.display();

        Amazon obj4 = new Amazon("Washing Machine", "HomeAppliances", 22000);
        obj4.display();

        Amazon obj5 = new Amazon("Smart TV", "VisionTech", 35000);
        obj5.display();

        Amazon obj6 = new Amazon("Headphones", "SoundStore", 1999);
        obj6.display();

        Amazon obj7 = new Amazon("Office Chair", "FurnitureHub", 4999);
        obj7.display();
    }
}