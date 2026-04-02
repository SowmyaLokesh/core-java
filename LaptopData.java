class LaptopData {

    static String[] getBrands() {
        String[] a = {"Dell","HP","Lenovo","Apple","Asus","Acer","MSI","Samsung","Sony","LG"};
        return a;
    }

    static int[] getPrices() {
        int[] a = {40000,45000,50000,90000,55000,42000,65000,60000,70000,48000};
        return a;
    }

    static double[] getRatings() {
        double[] a = {4.2,4.1,4.3,4.8,4.0,3.9,4.4,4.2,4.1,4.0};
        return a;
    }

    static char[] getGrades() {
        char[] a = {'A','A','A','A','B','B','A','A','B','B'};
        return a;
    }

    static boolean[] getStock() {
        boolean[] a = {true,true,true,false,true,false,true,true,true,false};
        return a;
    }
}

class LaptopMain {
    public static void main(String[] args) {

        String[] a = LaptopData.getBrands();
        int[] b = LaptopData.getPrices();
        double[] c = LaptopData.getRatings();
        char[] d = LaptopData.getGrades();
        boolean[] e = LaptopData.getStock();

        for(int i=0;i<a.length;i++) System.out.println(a[i]);
        for(int i=0;i<b.length;i++) System.out.println(b[i]);
        for(int i=0;i<c.length;i++) System.out.println(c[i]);
        for(int i=0;i<d.length;i++) System.out.println(d[i]);
        for(int i=0;i<e.length;i++) System.out.println(e[i]);
    }
}