package Prob4;


import java.time.LocalDate;

public class CustOrderFactory {

    public static Customer createCustomer(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Customer name cannot be null");
        }
        return new Customer(name);
    }

    public static Order createOrder(Customer cust, LocalDate date) {
        if (cust == null) {
            throw new NullPointerException("Null customer");
        }
        if (date == null) {
            throw new IllegalArgumentException("Order date cannot be null");
        }
        Order ord = new Order(date);
        cust.addOrder(ord);
        return ord;
    }

    public static Item createItem(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Item name cannot be null");
        }
        return new Item(name);
    }
}