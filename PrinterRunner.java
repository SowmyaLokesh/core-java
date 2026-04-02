class PrinterRunner {
    public static void main(String[] args) {

        Printer.checkPrinter();
        Printer.turnOnPrinter();
        Printer.checkPrinter();

        int p = Printer.getPages();
        System.out.println("Pages: " + p);
    }
}