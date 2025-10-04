package com.onetoone.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.onetoone.dto.CustomDTO;
import com.onetoone.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
	
	@Query(value = "SELECT new com.onetoone.dto.CustomDTO(c.name, p.city) FROM Customer c JOIN c.product p ")
	
	Page<CustomDTO> getCustomDTO(Pageable pageable);
}
