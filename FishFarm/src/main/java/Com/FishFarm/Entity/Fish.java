package Com.FishFarm.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Fish {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Integer ageInDays;
    private Integer quantity;
    private String sizeCategory;
    private Double price;
    private Boolean readyForSale;


    public Fish(){

    }
    public Fish(Long id,String name,Integer ageInDays,Integer quantity,String sizeCategory,
                Double price, Boolean readyForSale){
        this.id = id;
        this.name = name;
        this.ageInDays = ageInDays;
        this.quantity = quantity;
        this.sizeCategory = sizeCategory;
        this.price = price;
        this.readyForSale = readyForSale;

    }

    //getter and setter


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getAgeInDays() {
        return ageInDays;
    }

    public void setAgeInDays(Integer ageInDays) {
        this.ageInDays = ageInDays;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getSizeCategory() {
        return sizeCategory;
    }

    public void setSizeCategory(String sizeCategory) {
        this.sizeCategory = sizeCategory;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Boolean getReadyForSale() {
        return readyForSale;
    }


    public void setReadyForSale(Boolean readyForSale) {
        this.readyForSale = readyForSale;
    }


    //to string method

    @Override
    public String toString() {
        return "Fish{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", ageInDays=" + ageInDays +
                ", quantity=" + quantity +
                ", sizeCategory='" + sizeCategory + '\'' +
                ", price=" + price +
                ", readyForSale=" + readyForSale +
                '}';
    }
}
