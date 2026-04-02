class Zomato {

    String dishName;
    String restaurantName;
    int price;

    // Default Constructor
    public Zomato() {
    }

    // Parameterized Constructor
    public Zomato(String dishName, String restaurantName, int price) {
        this.dishName = dishName;
        this.restaurantName = restaurantName;
        this.price = price;
    }

    // Display Method
    public void display() {
        System.out.println(dishName);
        System.out.println(restaurantName);
        System.out.println(price);
        System.out.println("----------------------");
    }
}