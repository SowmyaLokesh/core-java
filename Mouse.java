class Mouse {

    void brand() {
        System.out.println("Mouse Brand: Logitech");
    }

    void price(int p) {
        System.out.println("Mouse Price: " + p);
    }

    int dpi() {
        return 1600;
    }

    int total(int p, int tax) {
        return p + tax;
    }
}