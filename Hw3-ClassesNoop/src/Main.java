public class Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("john", 1000);
        BankAccount account2 = new BankAccount("Micheal", 2000);

        System.out.println("account 1: " + account1.getAccountId());
        System.out.println("account 2: " + account2.getAccountId());

        account1.deposit(500);
        account2.withdraw(200);

        account1.transferTo(account2,300);

        System.out.println("Did it change? " + (account1.withdraw(1000000)));

        System.out.println("account 1: " + account1.getAccountInfo());
        System.out.println("account 2: " + account2.getAccountInfo());

        System.out.println("Total accounts: " + BankAccount.getTotalAccounts());

        System.out.println("Next Account ID: " + BankAccount.getNextId());
        BankAccount account3 = new BankAccount("George", 4567);
        System.out.println("New account ID: " + account3.getAccountId());

        boolean test = account1.deposit(-100) || account1.transferTo(account1,500);
        System.out.println("Did any of the wrong tests went through? " + test); //should be false

        Bank b1 = new Bank("Discount", 5);
        b1.setAccounts(account1,account2);

        System.out.println("Bank info: " + b1.getBankInfo() + "\nTotal Balance: " + b1.getTotalBalance());

    }
}