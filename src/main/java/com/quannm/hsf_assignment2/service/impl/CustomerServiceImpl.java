package com.quannm.hsf_assignment2.service.impl;

import com.quannm.hsf_assignment2.entity.Customer;
import com.quannm.hsf_assignment2.repository.CustomerDAO;
import com.quannm.hsf_assignment2.service.CustomerService;
import com.quannm.hsf_assignment2.model.CustomerFX;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CustomerServiceImpl implements CustomerService {

    private final CustomerDAO customerDAO = new CustomerDAO();

    @Override
    public List<Customer> findAllCustomers() {
        // This method might be used by other backend services.
        // We will create a new method for the UI.
        return customerDAO.findAll();
    }

    @Override
    public Optional<Customer> findCustomerById(Long id) {
        return customerDAO.findById(id);
    }

    @Override
    public Customer updateCustomer(Long id, Customer customerDetails) {
        Customer customer = customerDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));

        customer.setCustomerName(customerDetails.getCustomerName());
        customer.setMobile(customerDetails.getMobile());
        // Update other fields as needed, but be careful with sensitive data like password or email

        customerDAO.save(customer);
        return customer;
    }

    @Override
    public void inActiveCustomer(Long id) {
        Customer customer = customerDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        // Đánh dấu khách hàng là không hoạt động (inactive)
        customer.setInactive(true);
        customerDAO.save(customer);
    }

    public ObservableList<CustomerFX> getAllActiveCustomers() {
        List<Customer> customersFromDB = customerDAO.findByInactiveFalse();
        return customersFromDB.stream()
                .map(this::convertToCustomerFX)
                .collect(Collectors.toCollection(FXCollections::observableArrayList));
    }

    private CustomerFX convertToCustomerFX(Customer customer) {
        return new CustomerFX(
                customer.getId(),
                customer.getCustomerName(),
                customer.getEmail(),
                customer.getMobile(),
                customer.getBirthday(),
                customer.getIdentityCard(),
                customer.getAccount().getRole()
        );
    }

    public void updateCustomerDetails(CustomerFX customerFX) {
        Customer customer = customerDAO.findById(customerFX.getId())
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + customerFX.getId()));
        // Update fields from FX model
        customer.setCustomerName(customerFX.getCustomerName());
        customer.setMobile(customerFX.getMobile());
        customer.setBirthday(customerFX.getBirthday());
        customer.setIdentityCard(customerFX.getIdentityCard());
        // Note: We are not updating email, password, or role from this form.
        customerDAO.save(customer);
    }
}
