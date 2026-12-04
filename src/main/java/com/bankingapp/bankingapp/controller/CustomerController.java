package com.bankingapp.bankingapp.controller;

import com.bankingapp.bankingapp.dto.CustomerRequestDTO;
import com.bankingapp.bankingapp.dto.CustomerResponseDTO;
import com.bankingapp.bankingapp.entity.Customer;
import com.bankingapp.bankingapp.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<CustomerResponseDTO> registerCustomer( @Valid @RequestBody CustomerRequestDTO customerRequestDTO){
        Customer customer = customerService.registerCustomer(customerRequestDTO);
        CustomerResponseDTO customerResponseDTO = new CustomerResponseDTO();
        customerResponseDTO.setId(customer.getId());
        customerResponseDTO.setName(customer.getName());
        customerResponseDTO.setEmail(customer.getEmail());
        return  ResponseEntity.status(HttpStatus.CREATED).body(customerResponseDTO);

    }

    @GetMapping
    public ResponseEntity<List<CustomerResponseDTO>> getAllCustomers(){
        List<Customer> customers = customerService.getAllCustomers();
        List<CustomerResponseDTO> customerResponseDTOS = customers.stream().map(
                customer ->{
                    CustomerResponseDTO responseDTO = new CustomerResponseDTO();
                    responseDTO.setId(customer.getId());
                    responseDTO.setName(customer.getName());
                    responseDTO.setEmail(customer.getEmail());
                    return  responseDTO;
                }
        ).toList();
        return ResponseEntity.ok(customerResponseDTOS);
    }


    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> getCustomerById(@PathVariable Long id){
        Customer customer = customerService.getCustomerById(id);
        CustomerResponseDTO customerResponseDTO = new CustomerResponseDTO();
        customerResponseDTO.setId(customer.getId());
        customerResponseDTO.setName(customer.getName());
        customerResponseDTO.setEmail(customer.getEmail());
        return ResponseEntity.ok(customerResponseDTO);
    }
}
