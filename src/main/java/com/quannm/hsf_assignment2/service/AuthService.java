package com.quannm.hsf_assignment2.service;

import com.quannm.hsf_assignment2.entity.Customer;

import java.time.LocalDate;

public interface AuthService {

    /**
     * Đăng ký một khách hàng mới.
     * @throws IllegalStateException nếu email đã được sử dụng.
     */
    Customer registerCustomer(String name, String email, String password, String mobile, LocalDate birthday, String identityCard, String licenceNumber, LocalDate licenceDate);

    /**
     * Xác thực người dùng.
     * @return Đối tượng Customer nếu đăng nhập thành công, ngược lại trả về null.
     */
    Customer login(String email, String password);
}