class Doctor {

    String doctorName;
    String specialization;
    int fees;
    int experience;
    String hospital;

    public Doctor(String doctorName, String specialization) {
        this.doctorName = doctorName;
        this.specialization = specialization;

        System.out.println("Doctor: " + doctorName + " specializes in " + specialization);
    }

    public Doctor(String doctorName, String specialization, int fees, int experience) {
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.fees = fees;
        this.experience = experience;

        System.out.println(doctorName + " specializes in " + specialization + " charging " + fees + " with " + experience + " years experience");
    }

    public Doctor(String doctorName, String specialization, String hospital) {
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.hospital = hospital;

        System.out.println(doctorName + " specializes in " + specialization + " at " + hospital);
    }
}