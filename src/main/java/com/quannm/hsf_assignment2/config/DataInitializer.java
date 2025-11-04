package com.quannm.hsf_assignment2.config;

import com.quannm.hsf_assignment2.entity.Account;
import com.quannm.hsf_assignment2.entity.Customer;
import com.quannm.hsf_assignment2.repository.AccountDAO;
import com.quannm.hsf_assignment2.repository.CustomerDAO;
import com.quannm.hsf_assignment2.utils.PasswordUtil;

import java.time.LocalDate;

public class DataInitializer {

    // Khởi tạo DAO thủ công, không cần Spring
    private final AccountDAO accountDAO = new AccountDAO();
    private final CustomerDAO customerDAO = new CustomerDAO();

    public void run() {
        String adminEmail = "admin@gmail.com";

        // Kiểm tra xem admin đã tồn tại chưa
        // DAO của chúng ta trả về null nếu không tìm thấy, không phải Optional
        if (customerDAO.findByEmail(adminEmail) == null) {
            System.out.println("Default admin not found. Creating a new one...");

            // Tạo Account trước
            Account account = new Account();
            account.setAccountName(adminEmail);
            account.setRole("ADMIN");

            // Tạo Customer tương ứng
            Customer admin = new Customer();
            admin.setCustomerName("System Admin");
            admin.setEmail(adminEmail);
            // Sử dụng PasswordUtil của chúng ta để mã hóa mật khẩu
            admin.setPassword(PasswordUtil.hashPassword("123123"));
            admin.setMobile("0123456789");
            admin.setBirthday(LocalDate.of(1990, 1, 1));
            admin.setIdentityCard("000000001");
            admin.setLicenceNumber("AD123456");
            admin.setLicenceDate(LocalDate.now());
            admin.setInactive(false);

            // 1. Lưu Account vào DB trước để nó có ID
            accountDAO.save(account);

            // 2. Liên kết Customer với Account đã được lưu
            admin.setAccount(account);
            // 3. Bây giờ mới lưu Customer
            customerDAO.save(admin);

            System.out.println("Default admin created: " + adminEmail + " | password: 123123");
        } else {
            System.out.println("Admin already exists, skip seeding.");
        }
    }
}