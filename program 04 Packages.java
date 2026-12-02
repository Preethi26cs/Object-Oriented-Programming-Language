package Transaction;

public class Account {
int accountNumber;
double balance;

public Account(int accountNumber, double balance) {
    this.accountNumber = accountNumber;
    this.balance = balance;
}

public void deposit(double amount) {
    balance = balance + amount;
    System.out.println("Amount deposited: " + amount);
}

public void withdraw(double amount) {
    if (amount <= balance) {
        balance = balance - amount;
        System.out.println("Amount withdrawn: " + amount);
    } else {
        System.out.println("Insufficient balance");
    }
}

public int getAccountNumber() {
    return accountNumber;
}

public double getBalance() {
    return balance;
}
}


package reports;

import Transaction.Account;

   public class TransactionReport {
      public void generateReport(Account a) {
         System.out.println("\n--- Transaction Report ---");
         System.out.println("Account Number: " + a.getAccountNumber());
         System.out.println("Current Balance: " + a.getBalance());
   }
}

import Transaction.Account;
import reports.TransactionReport;

public class Mainpackage {
public static void main(String[] args) {
Account a = new Account(101, 5000);

    a.deposit(2000);
    a.withdraw(1000);

    TransactionReport r = new TransactionReport();
    r.generateReport(a);
    
    System.out.println("Name:Preethi M");
    System.out.println("USN:1BM26CS568-T");
    
}
}
