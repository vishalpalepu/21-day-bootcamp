// CustomerRecordDemo — Create record Customer(String id, String name, double balance) 
// with a compact constructor that throws IllegalArgumentException if balance < 0

import java.util.*;
class CustomerRecordDemo{
    record Customer(String id, String name, double balance){
        //compact constructor
        public Customer{
            if(balance < 0){
                throw new IllegalArgumentException("Balance cannot be Negative");
            }
        }
    }

    public static Optional<Customer> findById(List<Customer> customers, String id){
        return customers.stream().filter(c -> c.id().equals(id)).findFirst();
    }

public static void main(String[] args) {

        List<Customer> customers = List.of(
            new Customer("C101", "John", 5000),
            new Customer("C102", "Alex", 3000),
            new Customer("C103", "David", 7000)
        );

        Customer customer = findById(customers, "C101")
                .orElseThrow();

        System.out.println(customer.name());
        System.out.println(customer.balance());
    }

    }
