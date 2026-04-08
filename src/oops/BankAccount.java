/* Create a class BankAccount with deposit and withdrawal methods. */

package oops;

public class BankAccount {

    private double balance;
    private double amount;

    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) {
        this.amount = amount;
        balance = balance - amount;
        System.out.println("Withdrawing: " + amount);
    }

    public void deposit(double amount) {
        this.amount = amount;
        balance = balance + amount;
        System.out.println("Depositing: " + amount);
    }

    public void deposit() {}
    public static void main(String[] args) {
        BankAccount object = new BankAccount();
        object.setBalance(10000);
        System.out.println("Balance: " + object.balance);
        object.withdraw(2000);
        object.deposit(3000);
        System.out.println("Final Balance: " + object.balance);
    }
}
