package com.victor.project.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.victor.project.models.Appointment;
import com.victor.project.models.AppointmentEnum;
import com.victor.project.models.Groomer;

public interface AppointmentRepository extends JpaRepository<Appointment, Long>{
	List<Appointment> findByGroomer_IdAndLocalDateTimeBetweenAndAppointmentStatusNot(Long groomerId, LocalDateTime rangeStart, LocalDateTime rangeEnd, AppointmentEnum status);
}
