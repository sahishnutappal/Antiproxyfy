package com.enterprise.attendance.repository;
import com.enterprise.attendance.model.AttendanceRecord;
import com.enterprise.attendance.model.Session;
import com.enterprise.attendance.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository extends JpaRepository<AttendanceRecord, Long> {
    boolean existsBySessionAndStudent(Session session, Student student);
}