package Com.FishFarm.Reposistory;

import Com.FishFarm.Entity.Attendance;
import Com.FishFarm.Entity.AttendanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface AttendanceRepository extends JpaRepository<Attendance,Long> {
    long countByDateAndStatus(LocalDate date, AttendanceStatus status);
}
