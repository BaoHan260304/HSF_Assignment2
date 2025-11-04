package com.quannm.hsf_assignment2;

import com.quannm.hsf_assignment2.config.DataInitializer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Tải file FXML cho màn hình đăng nhập
        // Đường dẫn này giả định login.fxml nằm trong thư mục /resources/com/quannm/hsf_assignment2/fxml/
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("fxml/login.fxml")));

        // Tạo Scene
        Scene scene = new Scene(root);

        // Thiết lập và hiển thị Stage (cửa sổ)
        stage.setTitle("FU Car Renting System - Login");
        stage.setScene(scene);
        stage.setResizable(false); // Ngăn người dùng thay đổi kích thước cửa sổ đăng nhập
        stage.show();
    }

    public static void main(String[] args) {
        // Khởi tạo dữ liệu ban đầu (ví dụ: tạo tài khoản admin)
        // Phải được gọi trước khi launch() để đảm bảo dữ liệu sẵn sàng
        DataInitializer dataInitializer = new DataInitializer();
        dataInitializer.run();
        launch(args);
    }


}
