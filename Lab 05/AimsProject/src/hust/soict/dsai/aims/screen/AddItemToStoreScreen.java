package hust.soict.dsai.aims.screen;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.store.Store;
import javax.swing.*;
import java.awt.*;

public abstract class AddItemToStoreScreen extends JFrame {
    protected Store store;
    protected Cart cart;
    protected JTextField tfTitle;
    protected JTextField tfCategory;
    protected JTextField tfCost;

    public AddItemToStoreScreen(Store store, Cart cart, String titleHeader) {
        this.store = store;
        this.cart = cart;

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());

        setJMenuBar(createMenuBar());

        JPanel panelHeader = new JPanel();
        panelHeader.add(new JLabel(titleHeader));
        cp.add(panelHeader, BorderLayout.NORTH);

        JPanel panelCenter = new JPanel(new GridLayout(0, 2, 10, 10));
        panelCenter.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelCenter.add(new JLabel("Title: "));
        tfTitle = new JTextField();
        panelCenter.add(tfTitle);

        panelCenter.add(new JLabel("Category: "));
        tfCategory = new JTextField();
        panelCenter.add(tfCategory);

        panelCenter.add(new JLabel("Cost: "));
        tfCost = new JTextField();
        panelCenter.add(tfCost);

        addCustomFields(panelCenter);

        cp.add(panelCenter, BorderLayout.CENTER);

        JButton btnAdd = new JButton("Add Item");
        btnAdd.addActionListener(e -> {
            addMedia();
        });
        cp.add(btnAdd, BorderLayout.SOUTH);

        setTitle(titleHeader);
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menuAims = new JMenu("AIMS");
        JMenuItem menuViewStore = new JMenuItem("View Store");
        menuViewStore.addActionListener(e -> {
            new StoreScreen(store, cart);
            dispose();
        });
        menuAims.add(menuViewStore);
        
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
        
        menuBar.add(menuAims);
        menuBar.add(menuUpdateStore);
        menuBar.add(menuCart);
        return menuBar;
    }

    protected abstract void addCustomFields(JPanel panel);
    protected abstract void addMedia();

    protected void clearFields() {
        tfTitle.setText("");
        tfCategory.setText("");
        tfCost.setText("");
    }
}