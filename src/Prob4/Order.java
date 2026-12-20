package Prob4;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private LocalDate orderDate;
    private List<Item> items;


    Order(LocalDate orderDate) {
        this.orderDate = orderDate;
        this.items = new ArrayList<Item>();
    }

    public void addItem(String name) {
        items.add(CustOrderFactory.createItem(name));
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    @Override
    public String toString() {
        return orderDate + ": " + items.toString();
    }
}