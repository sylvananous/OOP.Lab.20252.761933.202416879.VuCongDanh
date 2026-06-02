package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;
import hust.soict.dsai.aims.store.Store;
import hust.soict.dsai.aims.exception.PlayerException;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class StoreScreen extends JFrame {
    private Store store;
    private Cart cart;

    public StoreScreen(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());

        cp.add(createNorth(), BorderLayout.NORTH);
        cp.add(createCenter(), BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Store");
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createNorth() {
        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(createMenuBar());
        north.add(createHeader());
        return north;
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menuAIMS = new JMenu("AIMS");
        JMenuItem menuViewStore = new JMenuItem("View Store");
        menuAIMS.add(menuViewStore);
        
        JMenu menuUpdateStore = new JMenu("Update Store");
        JMenuItem menuAddBook = new JMenuItem("Add Book");
        menuAddBook.addActionListener(e -> {
            new AddBookToStoreScreen(store, cart);
            dispose();
        });
        JMenuItem menuAddCD = new JMenuItem("Add CD");
        menuAddCD.addActionListener(e -> {
            new AddCompactDiscToStoreScreen(store, cart);
            dispose();
        });
        JMenuItem menuAddDVD = new JMenuItem("Add DVD");
        menuAddDVD.addActionListener(e -> {
            new AddDigitalVideoDiscToStoreScreen(store, cart);
            dispose();
        });
        menuUpdateStore.add(menuAddBook);
        menuUpdateStore.add(menuAddCD);
        menuUpdateStore.add(menuAddDVD);
        
        JMenu menuCart = new JMenu("Cart");
        JMenuItem menuViewCart = new JMenuItem("View Cart");
        menuViewCart.addActionListener(e -> new CartScreen(cart));
        menuCart.add(menuViewCart);
        
        menuBar.add(menuAIMS);
        menuBar.add(menuUpdateStore);
        menuBar.add(menuCart);
        return menuBar;
    }

    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));
        JLabel title = new JLabel("AIMS STORE");
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 50));
        title.setForeground(Color.CYAN);
        
        JButton btnViewCart = new JButton("View Cart");
        btnViewCart.addActionListener(e -> new CartScreen(cart));
        
        header.add(Box.createRigidArea(new Dimension(10, 0)));
        header.add(title);
        header.add(Box.createHorizontalGlue());
        header.add(btnViewCart);
        header.add(Box.createRigidArea(new Dimension(10, 0)));
        return header;
    }

    private JPanel createCenter() {
        JPanel center = new JPanel();
        center.setLayout(new GridLayout(3, 3, 10, 10));
        ArrayList<Media> mediaInStore = store.getItemsInStore();
        for (Media media : mediaInStore) {
            MediaStore cell = new MediaStore(media);
            center.add(cell);
        }
        return center;
    }

    private class MediaStore extends JPanel {
        private Media media;
        public MediaStore(Media media) {
            this.media = media;
            this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            
            JLabel title = new JLabel(media.getTitle());
            title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 20));
            title.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            JLabel cost = new JLabel("" + media.getCost() + " $");
            cost.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            JPanel container = new JPanel();
            container.setLayout(new FlowLayout(FlowLayout.CENTER));
            
            JButton btnAddToCart = new JButton("Add to cart");
            btnAddToCart.addActionListener(e -> {
                cart.addMedia(media);
                JOptionPane.showMessageDialog(null, "Đã thêm " + media.getTitle() + " vào giỏ hàng!");
            });
            container.add(btnAddToCart);
            
            if (media instanceof Playable) {
                JButton btnPlay = new JButton("Play");
                btnPlay.addActionListener(e -> {
                    try {
                        ((Playable) media).play();
                    } catch (PlayerException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Lỗi Hệ Thống", JOptionPane.ERROR_MESSAGE);
                    }
                });
                container.add(btnPlay);
            }
            
            this.add(Box.createVerticalGlue());
            this.add(title);
            this.add(cost);
            this.add(Box.createVerticalGlue());
            this.add(container);
            this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        }
    }
}