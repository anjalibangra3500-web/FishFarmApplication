package Com.FishFarm.Service;

import Com.FishFarm.Dto.AttendanceRequest;
import Com.FishFarm.Entity.Attendance;
import Com.FishFarm.Entity.Employee;
import Com.FishFarm.Reposistory.AttendanceRepository;
import Com.FishFarm.Reposistory.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceServiceImp implements AttendanceService{


    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceServiceImp(AttendanceRepository attendanceRepository, EmployeeRepository employeeRepository){
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }





    @Override
    public Attendance markAttendance(AttendanceRequest request) {
        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(()-> new
                        RuntimeException("Employee not found"));

        Attendance attendance = new Attendance();
        attendance.setEmployee(employee);
        attendance.setDate(request.getDate());
        attendance.setStatus(request.getStatus());
        return attendanceRepository.save(attendance);
    }

    @Override
    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    @Override
    public List<Attendance> getAttendanceByEmployee(Long employeeId) {
        return attendanceRepository.findAll()
                .stream()
                .filter( a ->
                        a.getEmployee().getId().equals(employeeId)).toList();
    }
}
