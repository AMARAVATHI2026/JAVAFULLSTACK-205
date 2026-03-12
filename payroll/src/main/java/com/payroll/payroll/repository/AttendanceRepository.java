package com.payroll.payroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.payroll.payroll.Entities.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

}