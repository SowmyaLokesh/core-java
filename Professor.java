class Professor {

    String profName;
    String course;
    int income;
    int yearsOfExp;
    String college;

    public Professor(String profName, String course) {
        this.profName = profName;
        this.course = course;

        System.out.println("Professor: " + profName + " teaches " + course);
    }

    public Professor(String profName, String course, int income, int yearsOfExp) {
        this.profName = profName;
        this.course = course;
        this.income = income;
        this.yearsOfExp = yearsOfExp;

        System.out.println(profName + " teaches " + course + " earning " + income + " with " + yearsOfExp + " years experience");
    }

    public Professor(String profName, String course, String college) {
        this.profName = profName;
        this.course = course;
        this.college = college;

        System.out.println(profName + " teaches " + course + " at " + college);
    }
}