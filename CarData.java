class CarData {

    static String[] getBrands() {
        String[] a = {"Toyota","Honda","BMW","Audi","Kia","Hyundai","Ford","Tata","Mahindra","Nissan"};
        return a;
    }

    static int[] getPrices() {
        int[] a = {800000,900000,4500000,5000000,700000,750000,850000,600000,950000,1000000};
        return a;
    }

    static double[] getRatings() {
        double[] a = {4.1,4.2,4.5,4.6,4.0,4.1,4.2,3.9,4.3,4.0};
        return a;
    }

    static char[] getGrades() {
        char[] a = {'A','A','A','A','B','B','A','B','A','B'};
        return a;
    }

    static boolean[] getStock() {
        boolean[] a = {true,true,false,true,true,false,true,true,false,true};
        return a;
    }
}

class CarMain {
    public static void main(String[] args) {

        String[] a = CarData.getBrands();
        int[] b = CarData.getPrices();
        double[] c = CarData.getRatings();
        char[] d = CarData.getGrades();
        boolean[] e = CarData.getStock();

        for(int i=0;i<a.length;i++) System.out.println(a[i]);
        for(int i=0;i<b.length;i++) System.out.println(b[i]);
        for(int i=0;i<c.length;i++) System.out.println(c[i]);
        for(int i=0;i<d.length;i++) System.out.println(d[i]);
        for(int i=0;i<e.length;i++) System.out.println(e[i]);
    }
}