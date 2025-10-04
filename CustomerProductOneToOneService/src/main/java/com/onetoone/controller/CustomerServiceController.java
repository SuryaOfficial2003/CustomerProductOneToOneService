package com.onetoone.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.onetoone.dto.CustomDTO;
import com.onetoone.dto.CustomerRequestDTO;
import com.onetoone.dto.CustomerResponseDTO;
import com.onetoone.service.CustomerProductService;



@RestController
@RequestMapping("/CustomerProductService")
public class CustomerServiceController {
	@Autowired
	CustomerProductService customerProductService;

	@PostMapping("/insert")
	public CustomerResponseDTO insert(@RequestBody CustomerRequestDTO dto) {
		System.out.println(dto.toString());

		return customerProductService.insert(dto);
	}

	@DeleteMapping("/deleteById")
	public void deleteById(@RequestParam int id) {
		customerProductService.deleteById(id);
	}

	@GetMapping("/displayAll")
	public List<CustomerResponseDTO> displayAll() {

		return customerProductService.displayAll();

	}

	@GetMapping("/displayById")
	public CustomerRequestDTO displayById(@RequestParam int id) {
		return customerProductService.displayById(id);
	}

	@PostMapping("/update")
	public CustomerResponseDTO update(@RequestParam int id, @RequestBody CustomerRequestDTO dto) {

		return customerProductService.update(id, dto);
	}

	@GetMapping("/getCustomerByPage")
	public Page<CustomerResponseDTO> getCustomerByPage(@RequestParam int page, @RequestParam int size) {
		return customerProductService.getCustomerByPage(page, size);
	}

	@GetMapping("/getCustomerByPageWithSort")
	public Page<CustomerResponseDTO> getCustomerByPageWithSort(@RequestParam int page,@RequestParam int size,@RequestParam String field,@RequestParam String direction) {
		return customerProductService.getCustomerByPageWithSort(page, size, field, direction);
				}

	@GetMapping("/getCustomDTO")
	public Page<CustomDTO> getCustomDTO(@RequestParam int page, @RequestParam int size, @RequestParam String field,
			@RequestParam String direction) {
		return customerProductService.getCustomDTO(page, size, field, direction);

	}

}
