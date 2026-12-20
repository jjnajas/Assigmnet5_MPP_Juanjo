package Prob4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Customer {
    private String name;
    private List<Order> orders;


    Customer(String name) {
        this.name = name;
        this.orders = new ArrayList<Order>();
    }

    void addOrder(Order order) {
        orders.add(order);
    }

    public String getName() {
        return name;
    }

    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }
}