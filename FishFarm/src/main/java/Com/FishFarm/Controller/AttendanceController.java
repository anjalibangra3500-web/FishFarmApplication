package Com.FishFarm.Controller;

import Com.FishFarm.Dto.AttendanceRequest;
import Com.FishFarm.Entity.Attendance;
import Com.FishFarm.Service.AttendanceService;
import lombok.Getter;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    private final AttendanceService service;

    public AttendanceController(AttendanceService service){
        this.service = service;
    }
    @PostMapping
    public Attendance markAttendance(@RequestBody AttendanceRequest request){
        return service.markAttendance(request);
    }

    @GetMapping
    public List<Attendance> getAllAttendance(){
        return service.getAllAttendance();
    }
    @GetMapping("/employee/{employeeId}")
    public List<Attendance>getByEmployee(@PathVariable Long employeeId){
        return service.getAttendanceByEmployee(employeeId);

    }
    @PostMapping("/test")
    public String test(){
        return "employee working";
    }


}
