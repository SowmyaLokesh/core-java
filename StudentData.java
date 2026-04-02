class StudentData {

    static String[] getNames() {
        String[] a = {"Ram","Sam","Ravi","Anu","Meena","Kiran","Raju","David","John","Asha"};
        return a;
    }

    static int[] getRollNumbers() {
        int[] a = {1,2,3,4,5,6,7,8,9,10};
        return a;
    }

    static double[] getMarks() {
        double[] a = {80,75,90,88,92,70,85,79,95,89};
        return a;
    }

    static char[] getGrades() {
        char[] a = {'A','B','A','A','A','B','A','B','A','A'};
        return a;
    }

    static boolean[] getResults() {
        boolean[] a = {true,true,true,true,true,true,true,true,true,true};
        return a;
    }
}

class StudentMain {
    public static void main(String[] args) {

        String[] a = StudentData.getNames();
        int[] b = StudentData.getRollNumbers();
        double[] c = StudentData.getMarks();
        char[] d = StudentData.getGrades();
        boolean[] e = StudentData.getResults();

        for(int i=0;i<a.length;i++) System.out.println(a[i]);
        for(int i=0;i<b.length;i++) System.out.println(b[i]);
        for(int i=0;i<c.length;i++) System.out.println(c[i]);
        for(int i=0;i<d.length;i++) System.out.println(d[i]);
        for(int i=0;i<e.length;i++) System.out.println(e[i]);
    }
}