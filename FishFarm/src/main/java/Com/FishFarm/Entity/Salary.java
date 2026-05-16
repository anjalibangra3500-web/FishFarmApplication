package Com.FishFarm.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.*;

@Entity
public class Salary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="employee_id", nullable = false)
    private Employee employee;

    private String month;

    private Integer presentDays;

    private Double calculatedSalary;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    public Salary() {}
    public Long getId() {
        return id;
    }

    public Employee getEmployee() {
        return employee;
    }
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public String getMonth() {
        return month;
    }
    public void setMonth(String month) {
        this.month = month; }

    public Integer getPresentDays() {
        return presentDays; }
    public void setPresentDays(Integer presentDays) {
        this.presentDays = presentDays; }

    public Double getCalculatedSalary() {
        return calculatedSalary;
    }
    public void setCalculatedSalary(Double calculatedSalary) {
        this.calculatedSalary = calculatedSalary;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }
    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
