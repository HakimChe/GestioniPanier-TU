public class Item {
    int id ;
    String nom ;
    double totalAmount ;

    public  Item(int id, String nom, double totalAmount) {
        this.id = id;
        this.nom = nom;
        this.totalAmount = totalAmount;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

}
