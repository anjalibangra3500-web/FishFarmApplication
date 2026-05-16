package Com.FishFarm.Entity;
import jakarta.persistence.*;

@Entity
@Table(name = "sales")
public class Sales {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fishType;

    private int quantity;

    private double price;

    private double totalAmount;

    // Constructors
    public Sales() {}

    public Sales(String fishType, int quantity, double price, double totalAmount) {
        this.fishType = fishType;
        this.quantity = quantity;
        this.price = price;
        this.totalAmount = totalAmount;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public String getFishType() {
        return fishType;
    }
    public void setFishType(String fishType) {
        this.fishType = fishType;
    }

    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
