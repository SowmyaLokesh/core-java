class StoreData {

    // Method 1
    static int[] getNumbers() {
        int[] numbers = {10,20,30,40,50,60,70,80,90,100};
        return numbers;
    }

    // Method 2
    static String[] getNames() {
        String[] names = {"Ram","Sam","Ravi","Anu","Priya","John","Kiran","Raju","Meena","David"};
        return names;
    }

    // Method 3
    static double[] getPrices() {
        double[] prices = {10.5,20.2,30.3,40.4,50.5,60.6,70.7,80.8,90.9,100.1};
        return prices;
    }

    // Method 4
    static char[] getGrades() {
        char[] grades = {'A','B','C','A','B','A','C','B','A','B'};
        return grades;
    }

    // Method 5
    static boolean[] getStatus() {
        boolean[] status = {true,false,true,true,false,true,false,true,false,true};
        return status;
    }
}

class MainClass {

    public static void main(String[] args) {

        int[] numbers = StoreData.getNumbers();
        String[] names = StoreData.getNames();
        double[] prices = StoreData.getPrices();
        char[] grades = StoreData.getGrades();
        boolean[] status = StoreData.getStatus();

        System.out.println("Numbers:");
        for(int i=0;i<numbers.length;i++){
            System.out.println(numbers[i]);
        }

        System.out.println("Names:");
        for(int i=0;i<names.length;i++){
            System.out.println(names[i]);
        }

        System.out.println("Prices:");
        for(int i=0;i<prices.length;i++){
            System.out.println(prices[i]);
        }

        System.out.println("Grades:");
        for(int i=0;i<grades.length;i++){
            System.out.println(grades[i]);
        }

        System.out.println("Status:");
        for(int i=0;i<status.length;i++){
            System.out.println(status[i]);
        }
    }
}