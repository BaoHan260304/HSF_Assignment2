package com.quannm.hsf_assignment2.service.impl;

import com.quannm.hsf_assignment2.entity.Account;
import com.quannm.hsf_assignment2.entity.Customer;
import com.quannm.hsf_assignment2.repository.AccountDAO;
import com.quannm.hsf_assignment2.repository.CustomerDAO;
import com.quannm.hsf_assignment2.service.AuthService;
import com.quannm.hsf_assignment2.utils.PasswordUtil;

import java.time.LocalDate;

public class AuthServiceImpl implements AuthService {

    // Thay thế các Repository của Spring bằng các DAO thủ công
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final AccountDAO accountDAO = new AccountDAO();

    @Override
    public Customer registerCustomer(String name, String email, String password, String mobile, LocalDate birthday, String identityCard, String licenceNumber, LocalDate licenceDate) {
        // Sử dụng DAO để kiểm tra, DAO trả về null nếu không tìm thấy
        if (customerDAO.findByEmail(email) != null) {
            throw new IllegalStateException("Email already in use");
        }

        // 1. Tạo Account
        Account account = new Account();
        account.setAccountName(email); // Use email as account name
        account.setRole("Customer");

        // 2. Tạo Customer
        Customer customer = new Customer();
        customer.setCustomerName(name);
        customer.setEmail(email);
        // Sử dụng PasswordUtil của chúng ta để mã hóa
        customer.setPassword(PasswordUtil.hashPassword(password));
        customer.setMobile(mobile);
        customer.setBirthday(birthday);
        customer.setIdentityCard(identityCard);
        customer.setLicenceNumber(licenceNumber);
        customer.setLicenceDate(licenceDate);
        customer.setInactive(false);

        // 3. Lưu Account vào DB trước để nó có ID
        accountDAO.save(account);

        // 4. Liên kết Customer với Account đã được lưu
        customer.setAccount(account);

        // 5. Lưu Customer
        customerDAO.save(customer);

        return customer;
    }

    @Override
    public Customer login(String email, String password) {
        Customer customer = customerDAO.findByEmail(email);
        if (customer != null && !customer.isInactive() && PasswordUtil.checkPassword(password, customer.getPassword())) {
            return customer; // Đăng nhập thành công
        }
        return null; // Sai email, mật khẩu, hoặc tài khoản bị khóa
    }
}