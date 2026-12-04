package com.example.crudwithvaadin;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Spring Data JPA generates the implementation of this interface at runtime.
 * The SQL query is derived from the method name.
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {

	// used by the Vaadin GUI filter
	List<Customer> findByLastNameStartsWithIgnoreCase(String lastName);

	// used by GET /api/customers?name=...  (matches first OR last name, case-insensitive)
	List<Customer> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName,
			String lastName);
}
