import java.util.ArrayList;
public class Bank {
    static class Account {private String name;private String accountNumber;private double balance;
        public Account(String name, String accountNumber, double balance) {
            this.name = name;
            this.accountNumber = accountNumber;
            this.balance = balance;}
        public void deposit(double amount) { balance += amount; }
        public void withdraw(double amount) {
            if (amount <= balance) {balance -= amount;} 
            else {System.out.println("Insufficient funds in account: " + accountNumber);  } }
        public void display() {System.out.println("Name: " + name + ", Account Number: " + accountNumber + ", Balance: " + balance); }
        public String getAccountNumber() { return accountNumber; } }
    public static void main(String[] args) {
        ArrayList<Account> accounts = new ArrayList<>();
        Account acc1 = new Account("Abraham", "C0210", 10000.0);
        Account acc2 = new Account("Shamvu", "C0485", 20000.0);
        Account acc3 = new Account("Taehyung", "C0842", 60000.0);
        accounts.add(acc1); accounts.add(acc2);accounts.add(acc3);
        System.out.println("List of accounts:");
        for (Account acc : accounts) { acc.display();}
        System.out.println("\nAfter depositing 4000 into account1:");
        acc1.deposit(4000); acc1.display();
        System.out.println("No transaction in account2:"); acc2.display();
        System.out.println("After withdrawing 8000 from account3:");
        acc3.withdraw(8000);acc3.display();}}