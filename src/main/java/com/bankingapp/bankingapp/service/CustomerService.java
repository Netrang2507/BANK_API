package com.bankingapp.bankingapp.service;


import com.bankingapp.bankingapp.dto.CustomerRequestDTO;
import com.bankingapp.bankingapp.entity.Customer;
import com.bankingapp.bankingapp.exception.CustomerNotFoundException;
import com.bankingapp.bankingapp.exception.DuplicateEmailException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class CustomerService {

    private final List<Customer> customerList = new ArrayList<>();
    private Long nextCustomerId = 1L;

    public Customer registerCustomer(CustomerRequestDTO requestDTO) {

        boolean emailExists = customerList.stream().anyMatch(existingCustomer ->
                Objects.equals(existingCustomer.getEmail(), requestDTO.getEmail())
        );

        if (emailExists) {
            throw new DuplicateEmailException("Email already exists");
        }

        Customer customer = new Customer(
                nextCustomerId++,
                requestDTO.getName(),
                requestDTO.getEmail(),
                requestDTO.getPhone()
        );

        customerList.add(customer);

        return customer;
    }

    public List<Customer> getAllCustomers() {
        return customerList;
    }

    public Customer getCustomerById(Long id) {
        return customerList.stream().filter(customer ->
                        Objects.equals(customer.getId(), id))
                .findFirst()
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found with id: " + id));
    }

}
