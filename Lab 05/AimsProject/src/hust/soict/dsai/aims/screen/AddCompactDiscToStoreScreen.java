package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.store.Store;
import javax.swing.*;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfArtist;

    public AddCompactDiscToStoreScreen(Store store, Cart cart) {
        super(store, cart, "Add CD to Store");
    }

    @Override
    protected void addCustomFields(JPanel panel) {
        panel.add(new JLabel("Artist: "));
        tfArtist = new JTextField();
        panel.add(tfArtist);
    }

    @Override
    protected void addMedia() {
        try {
            String title = tfTitle.getText();
            String category = tfCategory.getText();
            float cost = Float.parseFloat(tfCost.getText());
            if (cost < 0) {
                throw new IllegalArgumentException("Giá tiền không thể âm!");
            }
            String artist = tfArtist.getText();
            CompactDisc cd = new CompactDisc(title, category, cost, 0, "", artist);
            store.addMedia(cd);
            JOptionPane.showMessageDialog(this, "Đã thêm CD vào cửa hàng!");
            clearFields();
            tfArtist.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Lỗi: Giá tiền phải là một số hợp lệ!", "Lỗi Nhập Liệu", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Lỗi Dữ Liệu", JOptionPane.ERROR_MESSAGE);
        }
    }
}