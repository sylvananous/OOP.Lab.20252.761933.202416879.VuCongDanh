package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.store.Store;
import javax.swing.*;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfDirector;
    private JTextField tfLength;

    public AddDigitalVideoDiscToStoreScreen(Store store, Cart cart) {
        super(store, cart, "Add DVD to Store");
    }

    @Override
    protected void addCustomFields(JPanel panel) {
        panel.add(new JLabel("Director: "));
        tfDirector = new JTextField();
        panel.add(tfDirector);

        panel.add(new JLabel("Length: "));
        tfLength = new JTextField();
        panel.add(tfLength);
    }

    @Override
    protected void addMedia() {
        try {
            String title = tfTitle.getText();
            String category = tfCategory.getText();
            float cost = Float.parseFloat(tfCost.getText());
            String director = tfDirector.getText();
            int length = Integer.parseInt(tfLength.getText());
            if (cost < 0 || length < 0) {
                throw new IllegalArgumentException("Giá tiền và độ dài không được âm!");
            }
            DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, director, length, cost);
            store.addMedia(dvd);
            JOptionPane.showMessageDialog(this, "Đã thêm DVD vào cửa hàng!");
            clearFields();
            tfDirector.setText("");
            tfLength.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Lỗi: Giá tiền và độ dài phải là số hợp lệ!", "Lỗi Nhập Liệu", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Lỗi Dữ Liệu", JOptionPane.ERROR_MESSAGE);
        }
    }
}