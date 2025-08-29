package com.customer.service.section18.controller;

import com.customer.service.section18.request.CustomerRequest;
import com.customer.service.section18.response.CustomerResponse;
import com.customer.service.section18.service.CustomerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/create")
    public CustomerResponse createCustomer(@RequestBody CustomerRequest customerRequest) {
        logger.info("Received request to create customer: {}", customerRequest.getName());
        return customerService.createCustomer(customerRequest);
    }

    @GetMapping("/getAllCustomers")
    public List<CustomerResponse> getAllCustomers() {
        logger.info("Received request to fetch all customers");
        return customerService.getAllCustomer();
    }

    @GetMapping("/getCustomerById/{id}")
    public CustomerResponse getCustomerById(@PathVariable Long id) {
        logger.info("Received request to fetch customer by id={}", id);
        return customerService.getCustomerById(id);
    }

    @PutMapping("/updateCustomer/{id}")
    public CustomerResponse updateCustomer(@PathVariable Long id,
                                           @RequestBody CustomerRequest customerRequest) {
        logger.info("Received request to update customer with ID={}", id);
        return customerService.updatedCustomerById(id, customerRequest);
    }

    @DeleteMapping("/deleteCustomer/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        logger.info("Received request to delete customer with ID={}", id);
        boolean deleted = customerService.deleteCustomer(id);
        if (deleted) {
            logger.info("Successfully deleted customer with ID={}", id);
            return "Customer deleted Successfully with ID=" + id;
        } else {
            logger.warn("Customer not found with ID={}", id);
            return "Customer not found with ID=" + id;
        }
    }
}
