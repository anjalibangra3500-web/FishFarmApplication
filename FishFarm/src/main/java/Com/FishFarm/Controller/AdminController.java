package Com.FishFarm.Controller;

import Com.FishFarm.Dto.DashboardResponse;
import Com.FishFarm.Entity.Attendance;
import Com.FishFarm.Entity.Employee;
import Com.FishFarm.Entity.Salary;
import Com.FishFarm.Service.AdminService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }
    @PostMapping("/employee")
    public Employee createEmployee(@RequestBody Employee employee) {
        return service.createEmployee(employee);
    }

    @PutMapping("/employee/{id}")
    public Employee updateEmployee(@PathVariable Long id,
                                   @RequestBody Employee employee) {
        return service.updateEmployee(id, employee);
    }

    @DeleteMapping("/employee/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
    }

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }


    //service control
    @GetMapping("/salaries")
    public List<Salary> getAllSalaries() {
        return service.getAllSalaries();
    }
// attendance controller
@GetMapping("/attendance")
public List<Attendance> getAllAttendance() {
    return service.getAllAttendance();
}

    @GetMapping("/dashboard")
    public DashboardResponse dashboard() {
        return service.getDashboardData();
    }
}
