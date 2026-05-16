package Com.FishFarm.Reposistory;

import Com.FishFarm.Entity.PaymentStatus;
import Com.FishFarm.Entity.Salary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SalaryRepository extends JpaRepository<Salary,Long> {
    long countByPaymentStatus(PaymentStatus status);
    Optional<Salary> findByEmployeeIdAndMonth(Long employeeId, String month);
}
