public class BankAccount {
    private int balance;
    private static int totalAccounts = 0;
    private int accNumber;

    public BankAccount(int balance) {
        this.balance = balance;
        totalAccounts++;
        this.accNumber = totalAccounts;
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }

    public int getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accNumber;
    }

    public void deposit(int deposit) {
        balance += deposit;
    }

    public void withdraw(int withdraw) {
        balance -= withdraw;
    }

    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(1000);
        BankAccount account2 = new BankAccount(2000);
        BankAccount account3 = new BankAccount(1000);


        account1.deposit(500);
        account2.withdraw(800);

        System.out.println("Account " + account1.getAccountNumber() + " balance: " + account1.getBalance());
        System.out.println("Account " + account2.getAccountNumber() + " balance: " + account2.getBalance());
        System.out.println("Account " + account3.getAccountNumber() + " balance: " + account3.getBalance());


        System.out.println("Total number of accounts: " + BankAccount.getTotalAccounts());
    }
}