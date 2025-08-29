package com.customer.service.section18.service.impl;

import com.customer.service.section18.model.CustomerModel;
import com.customer.service.section18.repository.CustomerRepository;
import com.customer.service.section18.request.CustomerRequest;
import com.customer.service.section18.response.CustomerResponse;
import com.customer.service.section18.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private static final Logger logger = LoggerFactory.getLogger(CustomerServiceImpl.class);

    private final CustomerRepository customerRepository;

    @Override
    public CustomerResponse createCustomer(CustomerRequest request) {
        logger.info("Creating new customer: {}", request.getName());
        CustomerModel model = CustomerModel.builder()
                .name(request.getName())
                .email(request.getEmail())
                .build();
        CustomerModel saved = customerRepository.save(model);
        logger.debug("Customer created with ID: {}", saved.getId());
        return mapToResponse(saved);
    }

    @Override
    public List<CustomerResponse> getAllCustomer() {
        logger.info("Fetching all customers");
        return customerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {
        logger.info("Fetching customer with ID={}", id);
        return customerRepository.findById(id)
                .map(this::mapToResponse)
                .orElse(null);
    }

    @Override
    public CustomerResponse updatedCustomerById(Long id, CustomerRequest request) {
        logger.info("Updating customer with ID={}", id);
        return customerRepository.findById(id)
                .map(existing -> {
                    existing.setName(request.getName());
                    existing.setEmail(request.getEmail());
                    CustomerModel updated = customerRepository.save(existing);
                    logger.debug("Customer updated successfully with ID={}", id);
                    return mapToResponse(updated);
                })
                .orElse(null);
    }

    @Override
    public boolean deleteCustomer(Long id) {
        logger.warn("Deleting customer with ID={}", id);
        if (customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
            return true;
        }
        logger.error("Delete failed, customer not found with ID={}", id);
        return false;
    }
    private CustomerResponse mapToResponse(CustomerModel model) {
        return new CustomerResponse(model.getId(), model.getName(), model.getEmail());
    }
}
