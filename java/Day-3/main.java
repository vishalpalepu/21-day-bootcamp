import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
abstract class BankAccount {
    protected String accountHolder;
    protected double balance;

    // Constructor to enforce and initialize required fields
    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    // Concrete method using the initialized state
    public void deposit(double amount) {
        balance += amount;
        System.out.println(accountHolder + " deposited " + amount + ". New balance: " + balance);
    }

    // Abstract method left for subclasses to define
    public abstract void withdraw(double amount);
}

// Subclass calling the abstract class constructor
class SavingsAccount extends BankAccount {
    private double minimumBalance;

    public SavingsAccount(String accountHolder, double initialBalance, double minimumBalance) {
        // Calls BankAccount's constructor first
        super(accountHolder, initialBalance);
        this.minimumBalance = minimumBalance;
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrew " + amount + ". Remaining: " + balance);
        } else {
            System.out.println("Withdrawal denied: Minimum balance of " + minimumBalance + " required.");
        }
    }
}


class Student implements Comparable<Student> {

    int marks;

    Student(int marks) {
        this.marks = marks;
    }

    @Override // used in ordering 
    public int compareTo(Student other) {
        return Integer.compare(this.marks, other.marks);
    }
}
// Usage
public class main {
    public static void main(String[] args) {

        Runnable task = () -> {
            System.out.println("Running");
        };

        // Syntax (params)->{implementation}
        List<Student> students = new ArrayList<>();
        students.add(new Student( 85));
        students.add(new Student( 92));
        students.add(new Student( 78));

        Collections.sort(students); // ordered correctly because of the comparable 
        for(Student s : students){
            System.out.println(s.marks);
        }

        task.run();

    }
}
