package Com.FishFarm.Entity;

import jakarta.persistence.*;

@Entity
@Table(name ="feed")
public class Feed {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String feedName;
    private  String feedType;
    private Integer quantity;
    private Double priceperKg;
    private String supplierName;


    public Feed(){}

    public Feed(Long id, String feedName,String feedType,
                Integer quantity,Double priceperKg,String supplierName) {
        this.id = id;
        this.feedName = feedName;
        this.feedType = feedType;
        this.quantity = quantity;
        this.priceperKg = priceperKg;
        this.supplierName = supplierName;
    }

    //getter setter method

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFeedName() {
        return feedName;
    }

    public void setFeedName(String feedName) {
        this.feedName = feedName;
    }

    public String getFeedType() {
        return feedType;
    }

    public void setFeedType(String feedType) {
        this.feedType = feedType;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPriceperKg() {
        return priceperKg;
    }

    public void setPriceperKg(Double priceperKg) {
        this.priceperKg = priceperKg;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }
}
