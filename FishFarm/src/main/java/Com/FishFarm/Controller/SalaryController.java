package Com.FishFarm.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import Com.FishFarm.Entity.Salary;
import Com.FishFarm.Service.SalaryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salary")
public class SalaryController {
    private final SalaryService service;

    public SalaryController(SalaryService service) {
        this.service = service;
    }

    @PostMapping("/generate")
    public Salary generateSalary(@RequestParam Long employeeId,
                                 @RequestParam String month) {
        return service.generateSalary(employeeId, month);
    }

    @GetMapping
    public List<Salary> getAll() {
        return service.getAll();
    }

    @PutMapping("/pay/{id}")
    public Salary markAsPaid(@PathVariable Long id) {
        return service.markAsPaid(id);
    }
}
