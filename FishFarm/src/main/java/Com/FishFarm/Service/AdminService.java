package Com.FishFarm.Service;

import Com.FishFarm.Dto.DashboardResponse;
import Com.FishFarm.Entity.Attendance;
import Com.FishFarm.Entity.Employee;
import Com.FishFarm.Entity.Salary;

import java.util.List;

public interface AdminService {


    Employee createEmployee(Employee employee);

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);

    List<Employee> getAllEmployees();

    List<Salary> getAllSalaries();

    List<Attendance> getAllAttendance();

    DashboardResponse getDashboardData();
}
