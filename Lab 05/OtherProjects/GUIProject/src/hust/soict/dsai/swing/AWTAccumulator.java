package hust.soict.dsai.swing;

import java.awt.*;
import java.awt.event.*;

public class AWTAccumulator extends Frame {
    private TextField tfInput;
    private TextField tfOutput;
    private int sum = 0; // Tích lũy tổng, khởi tạo bằng 0 [cite: 12]

    // Constructor thiết lập giao diện và bộ xử lý sự kiện [cite: 12]
    public AWTAccumulator() {
        setLayout(new GridLayout(2, 2)); // Thiết lập bố cục dạng lưới [cite: 12]

        add(new Label("Enter an Integer: ")); // Thêm label hướng dẫn [cite: 13]
        tfInput = new TextField(10);
        add(tfInput);
        tfInput.addActionListener(new TFInputListener()); // Đăng ký sự kiện enter [cite: 13]

        add(new Label("The Accumulated Sum is: "));
        tfOutput = new TextField(10);
        tfOutput.setEditable(false); // Không cho phép người dùng sửa ô kết quả [cite: 14]
        add(tfOutput);

        setTitle("AWT Accumulator");
        setSize(350, 120);
        setVisible(true); // Hiển thị cửa sổ lên màn hình [cite: 14]
    }

    public static void main(String[] args) {
        new AWTAccumulator();
    }

    // Lớp nội (Inner class) xử lý sự kiện khi gõ số và ấn Enter [cite: 20]
    private class TFInputListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent evt) {
            int numberIn = Integer.parseInt(tfInput.getText()); // Ép kiểu chuỗi nhập vào thành số [cite: 16]
            sum += numberIn; // Cộng dồn vào tổng [cite: 17]
            tfInput.setText(""); // Xóa trống ô nhập [cite: 17]
            tfOutput.setText(sum + ""); // Hiển thị tổng mới [cite: 17]
        }
    }
}