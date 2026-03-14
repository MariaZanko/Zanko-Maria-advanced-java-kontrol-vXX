package ua.university.domain;


import java.util.Arrays;
import java.util.Optional;


public class order {

    private final String id ;
    private final OrderItem [] items;
    private String status ;


    // починається головний конструктор паблік ордер

    public order (String id, OrderItem[] items) {
        this.id = id ;
        this.items = items != null ? Arrays.copyOf ( items, items.length) : new OrderItem[0] ;
        this.status = "NEW"  ;


    }

    public order (String id) {
        this(id, new OrderItem[0]) ;
    }

    public Optional<OrderItem> FindItemByName (String name) {
        return Arrays.stream (items)
                .filter (item -> item.toString().contains (name))
                .findFirst();

    }

    public OrderItem[] getItems() {
        return Arrays.copyOf(items, items.length); // Defensive copy
    }

    public String getId() { return id; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
