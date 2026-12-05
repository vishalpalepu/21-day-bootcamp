// Create an Account class with private balance, deposit(double), 
// and withdraw(double) methods that reject non-positive amounts.

//Create InsufficientBalanceException extends
//RuntimeException, throw it on overdraft in withdraw(), and catch it in main

import java.util.List;

class Account{
    private double balance;

    Account(double balance){
        this.balance = balance;
    }

    void deposit(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("deposit money Cannot be less than or equal to Zero");
        }

        this.balance += amount;
    }

    void withdraw(double amount){
        if(amount > this.balance){
            // taken from the file InsufficientBalanceException.java file 
            // Note every public class should be in a unique file no tqo public in same file
            throw new InsufficientBalanceException("No Sufficient balance");
        }

        this.balance -= amount;
    }

    void printBalance(){
        System.out.println(this.balance);
    }
}

interface PaymentProcessor{
    public void pay(double amount);
}

// Create a PaymentProcessor interface with void
// pay(double amount) and two implementations (UpiPaymentProcessor,
// CardPaymentProcessor), then call both via the interface type.
class UpiPaymentProcessor implements PaymentProcessor{

    private Account account;
    UpiPaymentProcessor(Account account){
        this.account = account;
    }
    @Override
    public void pay(double amount){
        double charge = 0;
        if(amount > 5000){
            charge = amount * 0.05;
        }

        account.withdraw(amount + charge);
        System.out.println("UPI Payment Successful!");
        System.out.println("Payment: " + amount);
        System.out.println("Charge: " + charge);
    }
}


class CardPaymentProcessor implements PaymentProcessor{

    private Account account;
    CardPaymentProcessor(Account account){
        this.account = account;
    }
    @Override
    public void pay(double amount){
        double charge = 0;
        if(amount > 5000){
            charge = amount * 0.01;
        }

        account.withdraw(amount + charge);
        System.out.println("UPI Payment Successful!");
        System.out.println("Payment: " + amount);
        System.out.println("Charge: " + charge);
    }
}



public class BankAccountEncapsulation {
    
    record Transaction(String id, String type, double amount){};
    public static void main(String[] args) {
        List<Transaction> transactions = List.of(new Transaction("T1", "DEBIT", 1500),
    new Transaction("T2", "CREDIT", 2000),
    new Transaction("T3", "DEBIT", 500),
    new Transaction("T4", "DEBIT", 3000),
    new Transaction("T5", "CREDIT", 4000),
    new Transaction("T6", "DEBIT", 1200));

        double sum = transactions.stream().filter(t -> t.type().equals("DEBIT") && t.amount() > 1000)
        .mapToDouble(t -> t.amount())
        .sum();
    System.out.println("the Sum is "+ sum);
    }
}