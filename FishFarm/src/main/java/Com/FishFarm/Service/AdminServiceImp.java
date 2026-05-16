package Com.FishFarm.Service;

import Com.FishFarm.Dto.DashboardResponse;
import Com.FishFarm.Reposistory.*;
import Com.FishFarm.Entity.*;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImp implements AdminService {

    private final EmployeeRepository employeeRepo;
    private final SalaryRepository salaryRepo;
    private final AttendanceRepository attendanceRepo;
    private final FishRepository fishRepo;
    private final FeedRepository feedRepo;
    private final SalesRepository salesRepo;   // ✅ MISSING FIELD ADDED


    // ✅ Constructor Injection (FIXED)
    public AdminServiceImp(EmployeeRepository employeeRepo,
                           SalaryRepository salaryRepo,
                           AttendanceRepository attendanceRepo,
                           FishRepository fishRepo,
                           FeedRepository feedRepo,
                           SalesRepository salesRepo) {

        this.employeeRepo = employeeRepo;
        this.salaryRepo = salaryRepo;
        this.attendanceRepo = attendanceRepo;
        this.fishRepo = fishRepo;
        this.feedRepo = feedRepo;
        this.salesRepo = salesRepo;
    }

    // ================= EMPLOYEE =================

    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {

        Employee existing = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        existing.setName(employee.getName());
        existing.setDepartment(employee.getDepartment());
        existing.setRole(employee.getRole());
        existing.setSalary(employee.getSalary());
        existing.setPhone(employee.getPhone());
        existing.setEmail(employee.getEmail());
        existing.setActive(employee.isActive());

        return employeeRepo.save(existing);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepo.deleteById(id);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepo.findAll();
    }

    // ================= SALARY =================

    @Override
    public List<Salary> getAllSalaries() {
        return salaryRepo.findAll();
    }

    // ================= ATTENDANCE =================

    @Override
    public List<Attendance> getAllAttendance() {
        return attendanceRepo.findAll();
    }

    // ================= DASHBOARD =================

    @Override
    public DashboardResponse getDashboardData() {

        long totalEmployees = employeeRepo.count();
        long totalFishes = fishRepo.count();
        long totalFeeds = feedRepo.count();
        long totalSales = salesRepo.count();

        double totalRevenue = salesRepo.getTotalRevenue();

        return new DashboardResponse(
                totalEmployees,
                totalFishes,
                totalFeeds,
                totalSales,
                totalRevenue
        );
    }
}