package com.customer.service.section18.service;

import com.customer.service.section18.request.CustomerRequest;
import com.customer.service.section18.response.CustomerResponse;

import java.util.List;

public interface CustomerService {
    CustomerResponse createCustomer(CustomerRequest request);
    List<CustomerResponse> getAllCustomer();
    CustomerResponse getCustomerById(Long id);
    CustomerResponse updatedCustomerById(Long id, CustomerRequest request);
    boolean deleteCustomer(Long id);
}
