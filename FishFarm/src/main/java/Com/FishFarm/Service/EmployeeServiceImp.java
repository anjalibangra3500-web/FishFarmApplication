package Com.FishFarm.Service;

import Com.FishFarm.Entity.Employee;
import Com.FishFarm.Reposistory.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImp implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImp(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }


    @Override
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(()-> new
                        RuntimeException("Employee not Found"));
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
         Employee existing = getEmployeeById(id);
         existing.setName(employee.getName());
         existing.setDepartment(employee.getDepartment());
         existing.setRole(employee.getRole());
         existing.setSalary(employee.getSalary());
         existing.setEmail(employee.getEmail());

         return employeeRepository.save(existing);

    }

    @Override
    public void deleteEmployee(Long id) {
        Employee existing = getEmployeeById(id);
        existing.setActive(false);
        employeeRepository.save(existing);


    }
}
