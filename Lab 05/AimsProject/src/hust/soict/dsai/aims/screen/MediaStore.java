package hust.soict.dsai.aims.screen;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import hust.soict.dsai.aims.media.*;
import hust.soict.dsai.aims.cart.Cart; // Import lớp Cart

public class MediaStore extends JPanel {
    private Media media;

    // SỬA CONSTRUCTOR: Tiếp nhận thực thể giỏ hàng 'cart'
    public MediaStore(Media media, Cart cart) {
        this.media = media;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel cost = new JLabel("" + media.getCost() + " $");
        cost.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel container = new JPanel();
        container.setLayout(new FlowLayout(FlowLayout.CENTER));

        JButton btnAddToCart = new JButton("Add to cart");
        container.add(btnAddToCart);

        // 💥 XỬ LÝ SỰ KIỆN: Khi click nút "Add to cart"
        btnAddToCart.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cart.addMedia(media); // Gọi hàm logic thêm sản phẩm vào giỏ hàng thật
                // Hiển thị một thông báo pop-up nhỏ báo thành công
                JOptionPane.showMessageDialog(null, "Đã thêm \"" + media.getTitle() + "\" vào giỏ hàng thành công!");
            }
        });

        // Nếu sản phẩm có thể phát được (Playable) thì mới thêm nút Play
        if (media instanceof Playable) {
            JButton btnPlay = new JButton("Play");
            container.add(btnPlay);

            // 💥 XỬ LÝ SỰ KIỆN: Khi click nút "Play"
            btnPlay.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // Tạo một cửa sổ nhỏ JDialog mô phỏng việc đang chạy đĩa phim/nhạc
                    JDialog dialog = new JDialog();
                    dialog.setTitle("Playing Media");
                    dialog.setSize(350, 150);
                    dialog.setLayout(new GridBagLayout()); // Đưa chữ ra chính giữa cửa sổ nhỏ
                    
                    JLabel label = new JLabel("Đang phát: " + media.getTitle() + "...", SwingConstants.CENTER);
                    dialog.add(label);
                    
                    dialog.setLocationRelativeTo(null); // Hiện cửa sổ ở trung tâm màn hình máy tính
                    dialog.setVisible(true);
                }
            });
        }

        this.add(Box.createVerticalGlue());
        this.add(title);
        this.add(cost);
        this.add(Box.createVerticalGlue());
        this.add(container);
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }
}