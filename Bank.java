class Bank {

    String accountHolder;
    String accountType;
    int balance;
    int branchCode;
    String bankName;

    public Bank(String accountHolder, String accountType) {
        this.accountHolder = accountHolder;
        this.accountType = accountType;

        System.out.println("Account Holder: " + accountHolder + " has a " + accountType + " account");
    }

    public Bank(String accountHolder, String accountType, int balance, int branchCode) {
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = balance;
        this.branchCode = branchCode;

        System.out.println(accountHolder + " has a " + accountType + " account with balance " + balance + " at branch " + branchCode);
    }

    public Bank(String accountHolder, String accountType, String bankName) {
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.bankName = bankName;

        System.out.println(accountHolder + " has a " + accountType + " account in " + bankName);
    }
}