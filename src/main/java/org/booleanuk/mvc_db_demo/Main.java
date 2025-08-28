package org.booleanuk.mvc_db_demo;

import org.booleanuk.mvc_db_demo.model.pojo.Customer;
import org.booleanuk.mvc_db_demo.model.repository.CustomerRepository;

import java.util.List;

public class Main {

    public static void main(String[] args) {


        try {

            CustomerRepository cr = new CustomerRepository();
            List<Customer> customers = cr.getCustomers();

            System.out.println("Customers:\n");
            for (Customer c : customers)
                System.out.println(c);
            System.out.println("-----------------------------\n");

            Customer cId2 = cr.getCustomerById(2);
            System.out.println(cId2);
            System.out.println("-----------------------------\n");

//            cId2.setName("Guybrush");
//            cId2.setEmail("guybrush@threepwood.com");
//
//            cId2 = cr.updateCustomer(cId2);
//            System.out.println(cId2);
//            System.out.println("-----------------------------\n");
//
//            cId2 = cr.delete(2);
//            System.out.println(cId2);
//            System.out.println("-----------------------------\n");

            Customer newC = new Customer("Terry", "terry114@gmail.com", "fake street, 123", "123-456");
            newC = cr.add(newC);
            System.out.println(newC);
            System.out.println("-----------------------------\n");
        } catch (Exception e) {

            System.err.println("Error: " + e.getMessage());
        }
    }
}
