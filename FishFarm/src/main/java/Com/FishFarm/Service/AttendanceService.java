package Com.FishFarm.Service;

import Com.FishFarm.Dto.AttendanceRequest;
import Com.FishFarm.Entity.Attendance;

import java.util.List;

public interface AttendanceService {
    Attendance markAttendance(AttendanceRequest request);

    List<Attendance> getAllAttendance();
    List<Attendance>getAttendanceByEmployee(Long employeeId);

}
