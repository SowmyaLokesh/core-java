class FruitArrayExample {

    public static void main(String[] args) {

        // First array
        String[] fruits = {"Apple", "Banana", "Mango", "Orange"};

        // Second array
        int[] prices = {50, 30, 80, 60};

        System.out.println("Fruit Names:");
        for(String f : fruits){
            System.out.println(f);
        }

        System.out.println("Fruit Prices:");
        for(int p : prices){
            System.out.println(p);
        }
    }
}