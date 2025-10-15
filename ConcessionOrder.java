package jav1;

import java.util.HashMap;
import java.util.Map;

public class ConcessionOrder {
    private Customer customer;
    private Map<String, Integer> items;

    public ConcessionOrder(Customer customer) {
        this.customer = customer;
        this.items = new HashMap<>();
    }

    public void addItem(String item, int quantity) {
        items.put(item, items.getOrDefault(item, 0) + quantity);
    }

    public void displayOrder() {
        System.out.println("Concession order for " + customer.getName() + ":");
        for (String item : items.keySet()) {
            System.out.println(item + " x" + items.get(item));
        }
    }
}

