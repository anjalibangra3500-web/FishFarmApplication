package Com.FishFarm.Reposistory;

import Com.FishFarm.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    long countByActiveTrue();
}
