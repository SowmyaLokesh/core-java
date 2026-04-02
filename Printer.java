class Printer {

    static boolean isPrinterOn = false;
    static int pages = 50;

    static void checkPrinter() {
        if(isPrinterOn == false) {
            System.out.println("Printer is OFF");
        } else {
            System.out.println("Printer is ON");
        }
    }

    static void turnOnPrinter() {
        System.out.println("Turning ON Printer");
        isPrinterOn = true;
    }

    static int getPages() {
        return pages;
    }
}


