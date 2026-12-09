package com.victor.project.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.victor.project.models.Appointment;
import com.victor.project.models.AppointmentEnum;
import com.victor.project.models.Booking;
import com.victor.project.models.Customer;
import com.victor.project.models.Groomer;
import com.victor.project.models.Pet;
import com.victor.project.models.WeeklyAvailability;
import com.victor.project.repository.AppointmentRepository;
import com.victor.project.repository.GroomerRepository;
import com.victor.project.repository.WeeklyAvailabilityRepository;

@Service
public class BookingService {
	private final WeeklyAvailabilityService weeklyAvailabilityService;

	private final WeeklyAvailabilityRepository weeklyAvailabilityRepository;
	private GroomerRepository groomerRepo;
	private final AppointmentRepository appointmentRepo;

	public BookingService(GroomerRepository groomerRepo, WeeklyAvailabilityRepository weeklyAvailabilityRepository,
			WeeklyAvailabilityService weeklyAvailabilityService, AppointmentRepository appointmentRepo) {
		this.groomerRepo = groomerRepo;
		this.weeklyAvailabilityRepository = weeklyAvailabilityRepository;
		this.weeklyAvailabilityService = weeklyAvailabilityService;
		this.appointmentRepo = appointmentRepo;
	}

	public Booking createBooking(Booking booking) throws Exception {
		//
		for (Appointment appointment : booking.getAppointments() ) {
			
			Customer customer = appointment.getCustomer();
			Groomer groomer = appointment.getGroomer();
			Pet pet = appointment.getPet();

			if (pet != null || groomer != null || customer != null) {
				if (groomer.getStatus() == true) {
					if (pet.getCustomer().getId().equals(customer.getId())) {
						Set<WeeklyAvailability> test = groomer.getWeeklyAvailability();
						DayOfWeek requestedDay = appointment.getLocalDateTime().getDayOfWeek();
						LocalTime requestedTime = appointment.getLocalDateTime().toLocalTime();
						WeeklyAvailability groomerSch = null;
						for (WeeklyAvailability groomerSchedule : test) {
							if (groomerSchedule.getDayOfWeek() == requestedDay) {
								groomerSch = groomerSchedule;
								break;
							}
						}

						if (groomerSch == null) {
							throw new IllegalArgumentException("Groomer is not scheduled to work on " + requestedDay);
						}
						LocalDate bookingDate = appointment.getLocalDateTime().toLocalDate();
						LocalDateTime dayStart = bookingDate.atTime(groomerSch.getStartTime());
						LocalDateTime dayEnd = bookingDate.atTime(groomerSch.getEndTime());

						List<Appointment> existingAppointment = appointmentRepo
								.findByGroomer_IdAndLocalDateTimeBetweenAndAppointmentStatusNot(groomer.getId(),
										dayStart, dayEnd, AppointmentEnum.CANCELLED);

					}
				} else {
					throw new Exception("Groomer doesnt work here");
				}
			}
		}

		return null;

	}
}
