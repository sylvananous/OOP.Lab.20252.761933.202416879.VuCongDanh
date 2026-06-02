package hust.soict.dsai.javafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Painter extends Application {
    
    @Override
    public void start(Stage stage) throws Exception {
        // Tải cấu hình cây thư mục giao diện từ file FXML
        Parent root = FXMLLoader.load(getClass().getResource("Painter.fxml"));
        
        // Đưa giao diện vào Scene và thiết lập tiêu đề cho Stage
        Scene scene = new Scene(root);
        stage.setTitle("Painter Application");
        stage.setScene(scene);
        stage.show(); // Hiển thị ứng dụng lên màn hình
    }

    public static void main(String[] args) {
        // Kích hoạt tiến trình khởi chạy ứng dụng JavaFX
        launch(args);
    }
}