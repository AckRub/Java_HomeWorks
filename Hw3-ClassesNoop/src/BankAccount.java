public class BankAccount {
    private int accountId;
    private String ownerName;
    private double balance;
    private boolean isActive;

    private static int nextId = 1000;
    public static int totalAccounts = 0;

    public BankAccount(String ownerName) {
        this.ownerName = ownerName;

        accountId = nextId;
        nextId++;

        isActive = true;

        balance = 0;
        totalAccounts++;
    }
    public BankAccount(String ownerName, double initialBalance){
        this.ownerName = ownerName;

        accountId = nextId;
        nextId++;

        isActive = true;

        if (initialBalance < 0)
            balance = 0;
        else
            balance = initialBalance;

        totalAccounts++;
    }

    public boolean deposit(double amount){
        if (isActive && isValidAmount(amount)){
            balance += amount;
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount) {
        if (isActive && isValidAmount(amount) && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public boolean transferTo(BankAccount destination, double amount){
        if (destination != null && destination.accountId != this.accountId){
            // i don't check the other things since it's checked in the functions already
            boolean withdraw = this.withdraw(amount);
            boolean deposit = destination.deposit(amount);

            return (withdraw && deposit);
        }
        return false;
    }

    public boolean closeAccount() {
        if (isActive && balance == 0){
            isActive = false;
            return true;
        }
        return false;
    }

    public String getAccountInfo() {
        return "Account ID: " + accountId + ", Owner name: " + ownerName +
                ", Balance: " + balance + ", Active? " + isActive;
    }

    public int getAccountId() {
        return accountId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isActive() {
        return isActive;
    }

    public static int getNextId() {
        return nextId;
    }

    public boolean setOwnerName(String ownerName) {
        if (!ownerName.equals("")){
            this.ownerName = ownerName;
            return true;
        }

        else {
            System.out.println("can't set empty name!");
            return false;
        }
    }

    public static int getTotalAccounts(){
        return totalAccounts;
    }

    public static boolean isValidAmount(double amount){
        if (amount > 0)
            return true;
        return false;
    }

    public static int getNextAccountId(){
        return nextId;
    }


}
