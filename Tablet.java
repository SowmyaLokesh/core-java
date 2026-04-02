class Tablet {

    void company() {
        System.out.println("Tablet Company: Apple");
    }

    void price(int p) {
        System.out.println("Tablet Price: " + p);
    }

    int storage() {
        return 256;
    }

    int total(int p, int tax) {
        return p + tax;
    }
}