package com.adepetris.vacationbooking;

import com.adepetris.vacationbooking.dao.CustomerRepository;
import com.adepetris.vacationbooking.dao.DivisionRepository;
import com.adepetris.vacationbooking.entities.Customer;
import com.adepetris.vacationbooking.entities.Division;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class VacationBookingApplication {

	@Autowired
	DivisionRepository divisionRepository;
	@Autowired
	CustomerRepository customerRepository;

	public static void main(String[] args) {

		SpringApplication.run(VacationBookingApplication.class, args);
	}

	@EventListener(ApplicationReadyEvent.class)
	public void addExampleCustomers() {
		String[] firstNames = {"James", "Jim", "Carol", "Roger", "Uncle"};
		String[] lastNames = {"Smith", "Care", "Dom", "Fi", "Knu"};
		String[] addresses = {"121 Easy St.", "124 Easy St.", "90 Cyclops Lane", "42.5 Lane", "Next Door"};
		String[] postal_codes = {"55555", "55555", "20913", "82019", "89299"};
		String[] phones = {"1273489", "178924", "789235", "1489", "178904"};
		Division[] divisions = {
				divisionRepository.getReferenceById(31L),
				divisionRepository.getReferenceById(31L),
				divisionRepository.getReferenceById(9L),
				divisionRepository.getReferenceById(9L),
				divisionRepository.getReferenceById(9L),
		};
		Customer c;
		for (int i = 0; i < 5; i++){
			c = new Customer();
			c.setFirstName(firstNames[i]);
			c.setLastName(lastNames[i]);
			c.setAddress(addresses[i]);
			c.setPostal_code(postal_codes[i]);
			c.setPhone(phones[i]);
			c.setDivision(divisions[i]);
			customerRepository.save(c);
		}
	}

}
