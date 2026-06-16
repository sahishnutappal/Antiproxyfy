package com.enterprise.attendance.repository;
import com.enterprise.attendance.model.Session;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepository extends JpaRepository<Session, Long> {
}