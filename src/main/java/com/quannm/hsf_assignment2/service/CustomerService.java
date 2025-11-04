package com.quannm.hsf_assignment2.service;

import com.quannm.hsf_assignment2.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerService {
    List<Customer> findAllCustomers();

    Optional<Customer> findCustomerById(Long id);

    Customer updateCustomer(Long id, Customer customerDetails);

    void inActiveCustomer(Long id);
}