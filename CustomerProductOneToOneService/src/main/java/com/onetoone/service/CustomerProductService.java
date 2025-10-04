package com.onetoone.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.onetoone.dto.CustomDTO;
import com.onetoone.dto.CustomerRequestDTO;
import com.onetoone.dto.CustomerResponseDTO;
import com.onetoone.entity.Customer;
import com.onetoone.repository.CustomerRepository;

import jakarta.persistence.EntityNotFoundException;
@Service
public class CustomerProductService {
	@Autowired
	CustomerRepository customerRepository;
	@Autowired
	ModelMapper modelMapper;

	public CustomerResponseDTO insert(CustomerRequestDTO dto) {

		return modelMapper.map(customerRepository.save(modelMapper.map(dto, Customer.class)),
				CustomerResponseDTO.class);
	}

	public void deleteById(int id) {
		customerRepository.deleteById(id);
	}

	public List<CustomerResponseDTO> displayAll() {

		return customerRepository.findAll().stream().map(e -> modelMapper.map(e, CustomerResponseDTO.class))
				.collect(Collectors.toList());

	}

	public CustomerRequestDTO displayById(int id) {
		return modelMapper.map(customerRepository.findById(id), CustomerRequestDTO.class);

	}

	public CustomerResponseDTO update(int id, CustomerRequestDTO dto) {
		Customer existingCustomer = customerRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Customer not found" + id));
		if (dto.getName() != null) {
			existingCustomer.setName(dto.getName());
		}
		if (dto.getProduct() != null) {
			existingCustomer.getProduct().setName(dto.getProduct().getName());
			existingCustomer.getProduct().setCity(dto.getProduct().getCity());
		}
		return modelMapper.map(customerRepository.save(existingCustomer), CustomerResponseDTO.class);

	}

	public Page<CustomerResponseDTO> getCustomerByPage(int page, int size) {
		Pageable pageable = PageRequest.of(page - 1, size);
		return customerRepository.findAll(pageable).map(e -> modelMapper.map(e, CustomerResponseDTO.class));

	}

	public Page<CustomerResponseDTO> getCustomerByPageWithSort(int page, int size, String field, String direction) {
		Sort sort = Sort.by(Sort.Direction.fromString(direction), field);
		Pageable pageable = PageRequest.of(page, size, sort);
		Page<Customer> pList = customerRepository.findAll(pageable);
		return pList.map(e -> modelMapper.map(e, CustomerResponseDTO.class));
	}

	public Page<CustomDTO> getCustomDTO(int page, int size, String field, String direction) {
		Sort sort = Sort.by(Sort.Direction.fromString(direction), field);
		Pageable pageable = PageRequest.of(page, size, sort);
		Page<CustomDTO> pList = customerRepository.getCustomDTO(pageable);
		return pList;

	}

}
