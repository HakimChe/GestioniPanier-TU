import java.util.List;

public class Order {
    int id ;
    List<Item> cart;

    public Order(int id){
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
