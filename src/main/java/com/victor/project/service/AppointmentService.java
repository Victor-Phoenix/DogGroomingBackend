package com.victor.project.service;

import java.time.LocalTime;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.victor.project.models.Appointment;
import com.victor.project.models.Groomer;
import com.victor.project.models.WeeklyAvailability;
import com.victor.project.repository.GroomerRepository;
import com.victor.project.repository.WeeklyAvailabilityRepository;

@Service
public class AppointmentService {

    private final WeeklyAvailabilityRepository weeklyAvailabilityRepository;

	private GroomerRepository groomerRepo;
	
	public AppointmentService(GroomerRepository groomerRepo, WeeklyAvailabilityRepository weeklyAvailabilityRepository) {
		this.groomerRepo = groomerRepo;
		this.weeklyAvailabilityRepository = weeklyAvailabilityRepository;
	}
//	Method to change time of appointment
//	Method to cancel appointment
	
	//	TODO Before creating this, you must create shift. 
	//	Method to create appointment
	public Appointment CreateAppointment(Appointment appointment) {
		//Check if Groomer Exists
		Optional<Groomer> groomer = groomerRepo.findById(appointment.getGroomer().getId()); 
		if(groomer.isEmpty() != false) {
			// Check to see if booking time, is in availability of Groomer Shift
			Groomer g = groomer.get();
			Set<WeeklyAvailability> test = g.getWeeklyAvailability();
			
		}
// Check to see if pet is linked to Customer
		return null;
	}

}
