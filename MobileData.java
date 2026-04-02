class MobileData{

    static String[] brands(){
        String[] a={"Samsung","Vivo","Oppo","Apple","Realme","Nokia","MI","OnePlus","Moto","Sony"};
        return a;
    }

    static int[] price(){
        int[] a={10000,12000,15000,70000,14000,11000,13000,30000,16000,20000};
        return a;
    }

    static double[] rating(){
        double[] a={4.1,4.2,4.0,4.8,4.3,3.9,4.4,4.6,4.1,4.0};
        return a;
    }

    static char[] grade(){
        char[] a={'A','A','B','A','A','B','A','A','B','B'};
        return a;
    }

    static boolean[] stock(){
        boolean[] a={true,true,false,true,true,true,false,true,true,false};
        return a;
    }
}

class MobileMain{
    public static void main(String[] args){

        String[] a=MobileData.brands();
        int[] b=MobileData.price();
        double[] c=MobileData.rating();
        char[] d=MobileData.grade();
        boolean[] e=MobileData.stock();

        for(int i=0;i<a.length;i++) System.out.println(a[i]);
        for(int i=0;i<b.length;i++) System.out.println(b[i]);
        for(int i=0;i<c.length;i++) System.out.println(c[i]);
        for(int i=0;i<d.length;i++) System.out.println(d[i]);
        for(int i=0;i<e.length;i++) System.out.println(e[i]);
    }
}