package com.victor.project.config;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.victor.project.models.Address;
import com.victor.project.models.Appointment;
import com.victor.project.models.Customer;
import com.victor.project.models.Groomer;
import com.victor.project.models.GroomingPackage;
import com.victor.project.models.Pet;
import com.victor.project.models.WeeklyAvailability;
import com.victor.project.repository.AppointmentRepository;
import com.victor.project.repository.CustomerRepository;
import com.victor.project.repository.GroomerRepository;
import com.victor.project.repository.GroomingPackageRepository;
import com.victor.project.repository.PetRepository;

@Component
public class DataSeeder implements CommandLineRunner {

	private final GroomingPackageRepository groomingPackageRepository;

	private final CustomerRepository customerRepository;
	private final PetRepository petRepository;
	private final GroomerRepository groomerRepository;
	private final AppointmentRepository appointmentRepository;

	public DataSeeder(CustomerRepository customerRepository, PetRepository petRepository,
			GroomerRepository groomerRepository, AppointmentRepository appointmentRepository,
			GroomingPackageRepository groomingPackageRepository) {
		this.customerRepository = customerRepository;
		this.petRepository = petRepository;
		this.groomerRepository = groomerRepository;
		this.appointmentRepository = appointmentRepository;
		this.groomingPackageRepository = groomingPackageRepository;

	}

	@Override
	public void run(String... args) throws Exception {

		Long custSize = customerRepository.count();

		if (custSize <= 0) {

			Address firstAddy = new Address("Candy", "Lane", "CandyCity", "CandyKingdom");

			// Create demo pet
			Pet firstPet = new Pet();
			firstPet.setName("Bella");
			firstPet.setDateOfBirth(LocalDate.parse("2017-01-28"));
			firstPet.setRabiesVacExperation(LocalDate.parse("2027-06-01"));
			firstPet.setWeight(14);

			// Create Groomer
			Groomer firstGroomer = new Groomer();
			firstGroomer.setFirstName("Kristina");
			firstGroomer.setLastName("Smith");
			firstGroomer.setPhoneNumber("1112223333");
			firstGroomer.setHireDate(LocalDate.now());
			firstGroomer.setStatus(true);

			// Create demo groomingPackage
			GroomingPackage firstPackage = new GroomingPackage();
			firstPackage.setName("Demo Package");
			firstPackage.setPrice(new BigDecimal(20.99));

			GroomingPackage secondPackage = new GroomingPackage();
			secondPackage.setName("Demo Package");
			secondPackage.setPrice(new BigDecimal(20.99));
			// Create demo customer
			Customer firstCustomer = new Customer();
			firstCustomer.setFirstName("Victor");
			firstCustomer.setLastName("Tran");
			firstCustomer.setEmail("email@email.net");
			firstCustomer.setPhoneNumber("5552224444");
			firstCustomer.setAddress(firstAddy);
			Set<Pet> petSet = new HashSet<>();
			petSet.add(firstPet);

			// Create First Appointment
			Appointment firstAppointment = new Appointment();
			firstAppointment.setCustomer(firstCustomer);
			firstAppointment.setGroomer(firstGroomer);
			firstAppointment.setPet(firstPet);
//			firstAppointment.setGroomingPackage(firstPackage);
			firstAppointment.setLocalDateTime(LocalDateTime.now());

			Appointment secondAppointment = new Appointment();
			secondAppointment.setCustomer(firstCustomer);
			secondAppointment.setGroomer(firstGroomer);
			secondAppointment.setPet(firstPet);
//			secondAppointment.setGroomingPackage(secondPackage);
			secondAppointment.setLocalDateTime(LocalDateTime.now());

			Set<WeeklyAvailability> bundle = new HashSet<WeeklyAvailability>();
			// Set up FirstGroomer availability

			for (int i = 1; i <= 7; i++) {
				WeeklyAvailability weekly = new WeeklyAvailability();
				DayOfWeek day = DayOfWeek.of(i);
				weekly.setDayOfWeek(day);
				weekly.setStartTime(LocalTime.of(9, 15));
				weekly.setDefaultLunchStart(LocalTime.of(13, 15));
				weekly.setEndTime(LocalTime.of(18, 0));

				System.out.println("Finished creating Weekly bundle");
				bundle.add(weekly);
			}
			firstCustomer.setPets(petSet);
			firstPet.setCustomer(firstCustomer);


			customerRepository.save(firstCustomer);
			groomerRepository.save(firstGroomer);
			firstGroomer.setWeeklyAvailability(bundle);
			groomerRepository.save(firstGroomer);

			Set<WeeklyAvailability> test = firstGroomer.getWeeklyAvailability();
			DayOfWeek practice = firstAppointment.getLocalDateTime().getDayOfWeek();

			// Find the day matching with groomers availability
			for (WeeklyAvailability groomerSchdule : test) {
				/* TODO Check if groomer, pet, and customer exists first				
				* Use new method in AppointmentRepository to check if already existing appointment
				* TODO Create a LocalDateTime from DayOfWeek and localTime to check if date is in between */
				appointmentRepository.findByGroomer_IdAndLocalDateTimeBetweenAndAppointmentStatusNot(firstGroomer.getId(), test, null)
				if (groomerSchdule.getDayOfWeek() == practice) {
					System.out.println("The days match!");
					LocalTime time = LocalTime.of(9, 30);
					// This is for after we get working time
					// LocalTime time = firstAppointment.getLocalDateTime().toLocalTime();
					if (time.isAfter(groomerSchdule.getStartTime()) && time.isBefore(groomerSchdule.getEndTime())) {
						//TODO: check to see if groomer has another appointment that same time and day. 
						
						System.out.println("Client Booking Time is Valid");
						// Check if pet given is owned by customer 
						if(firstCustomer.getId().equals(firstPet.getCustomer().getId())) {
							System.out.println("Customer owns pet");
						}
					}
				}
			}
			test.contains(practice);
//			groomingPackageRepository.save(firstPackage);
//			groomingPackageRepository.save(secondPackage);
//			appointmentRepository.save(firstAppointment);
//			appointmentRepository.save(secondAppointment);

		}

	}

}
