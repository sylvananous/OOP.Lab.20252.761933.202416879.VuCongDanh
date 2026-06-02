package hust.soict.dsai.javafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class PainterController {

    @FXML
    private Pane drawingAreaPane; // Vùng vẽ tranh

    @FXML
    private RadioButton penRadioButton; // Lựa chọn bút vẽ

    @FXML
    private RadioButton eraserRadioButton; // Lựa chọn cục tẩy

    // Xử lý sự kiện khi bấm nút Clear: Xóa sạch các hình tròn trên Pane
    @FXML
    void clearButtonPressed(ActionEvent event) {
        drawingAreaPane.getChildren().clear(); //
    }

    // Xử lý sự kiện kéo chuột (Vẽ hình)
    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {
        // Mặc định ink color là màu đen để vẽ nét bút
        Color inkColor = Color.BLACK;
        
        // BÀI TẬP THỰC HÀNH (4.4): Nếu cục tẩy đang được chọn, chuyển mực thành màu trắng trùng màu nền
        if (eraserRadioButton.isSelected()) {
            inkColor = Color.WHITE; //
        }
        
        // Tạo một hình tròn nhỏ (bán kính bằng 4) tại đúng tọa độ con trỏ chuột
        Circle newCircle = new Circle(event.getX(), event.getY(), 4, inkColor); //
        
        // Thêm hình tròn vào danh sách phần tử con của vùng vẽ để hiển thị lên màn hình
        drawingAreaPane.getChildren().add(newCircle); //
    }
}