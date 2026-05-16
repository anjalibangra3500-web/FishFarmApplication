package Com.FishFarm.Service;

import Com.FishFarm.Entity.Salary;

import java.util.List;

public interface SalaryService {
    Salary generateSalary(Long employeeId, String month);

    List<Salary> getAll();

    Salary markAsPaid(Long salaryId);
}
