package ua.university.domain;
import java.util.Objects ;

public class OrderItem {
    private final String name ;
    private final String category ;
    private final double price ;

    public OrderItem (String name, String category, double price) {
        this.name = name ;
        this.category = category ;
        this.price = price ;
    }

    // гетери

    public String getCategory() {
        return category ; }

    public double getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o ) return true ;
        if ( o == null || getClass () != o.getClass() ) return false ;
        OrderItem item = (OrderItem) o ;
        return Double.compare(item.price, price) == 0 && Objects.equals (name, item.name) ;

}

@Override
    public int hashCode() {
        return Objects.hash (name, price) ;
}

}
