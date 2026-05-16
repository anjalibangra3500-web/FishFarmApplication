package Com.FishFarm.Service;

import Com.FishFarm.Entity.Attendance;
import Com.FishFarm.Entity.AttendanceStatus;
import Com.FishFarm.Entity.Employee;
import Com.FishFarm.Entity.Salary;
import Com.FishFarm.Reposistory.AttendanceRepository;
import Com.FishFarm.Reposistory.EmployeeRepository;
import Com.FishFarm.Reposistory.SalaryRepository;
import org.springframework.stereotype.Service;
import Com.FishFarm.Entity.*;

import java.util.List;

@Service
public class SalaryServiceImp implements SalaryService {
    private final SalaryRepository salaryRepository;
    private final EmployeeRepository employeeRepository;
    private final AttendanceRepository attendanceRepository;

    public SalaryServiceImp(SalaryRepository salaryRepository,
                             EmployeeRepository employeeRepository,
                             AttendanceRepository attendanceRepository) {
        this.salaryRepository = salaryRepository;
        this.employeeRepository = employeeRepository;
        this.attendanceRepository = attendanceRepository;
    }

    @Override
    public Salary generateSalary(Long employeeId, String month) {
        if (salaryRepository.findByEmployeeIdAndMonth(employeeId, month).isPresent()) {
            throw new RuntimeException("Salary already generated for this month");
        }

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        List<Attendance> attendanceList = attendanceRepository.findAll()
                .stream()
                .filter(a -> a.getEmployee().getId().equals(employeeId))
                .filter(a -> a.getDate().getMonth().toString().equalsIgnoreCase(month))
                .toList();

        long presentDays = attendanceList.stream()
                .filter(a -> a.getStatus() == AttendanceStatus.PRESENT)
                .count();

        double dailySalary = employee.getBaseSalary() / 30.0;
        double totalSalary = dailySalary * presentDays;
        Salary salary = new Salary();
        salary.setEmployee(employee);
        salary.setMonth(month.toUpperCase());
        salary.setPresentDays((int) presentDays);
        salary.setCalculatedSalary(totalSalary);
        salary.setPaymentStatus(PaymentStatus.PENDING);

        return salaryRepository.save(salary);
    }

    @Override
    public List<Salary> getAll() {
        return salaryRepository.findAll();
    }

    @Override
    public Salary markAsPaid(Long salaryId) {
        Salary salary = salaryRepository.findById(salaryId)
                .orElseThrow(() -> new RuntimeException("Salary not found"));

        salary.setPaymentStatus(PaymentStatus.PAID);
        return salaryRepository.save(salary);
    }
    }


