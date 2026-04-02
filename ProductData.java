class ProductData {

    static int[] getIds(){
        int[] a={101,102,103,104,105,106,107,108,109,110};
        return a;
    }

    static String[] getNames(){
        String[] a={"Soap","Brush","Shampoo","Bottle","Bag","Pen","Book","Glass","Chair","Table"};
        return a;
    }

    static double[] getPrices(){
        double[] a={10,20,30,40,50,60,70,80,90,100};
        return a;
    }

    static char[] getRatings(){
        char[] a={'A','B','A','B','A','A','B','A','B','A'};
        return a;
    }

    static boolean[] getAvailable(){
        boolean[] a={true,true,false,true,true,false,true,true,false,true};
        return a;
    }
}

class ProductMain{
    public static void main(String[] args){

        int[] a=ProductData.getIds();
        String[] b=ProductData.getNames();
        double[] c=ProductData.getPrices();
        char[] d=ProductData.getRatings();
        boolean[] e=ProductData.getAvailable();

        for(int i=0;i<a.length;i++) System.out.println(a[i]);
        for(int i=0;i<b.length;i++) System.out.println(b[i]);
        for(int i=0;i<c.length;i++) System.out.println(c[i]);
        for(int i=0;i<d.length;i++) System.out.println(d[i]);
        for(int i=0;i<e.length;i++) System.out.println(e[i]);
    }
}