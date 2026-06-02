package hust.soict.dsai.aims;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Track;
import hust.soict.dsai.aims.screen.StoreScreen;
import hust.soict.dsai.aims.store.Store;
import hust.soict.dsai.aims.exception.PlayerException;
import javax.swing.JOptionPane;

public class Aims {
    public static void main(String[] args) {
        Store store = new Store();
        Cart cart = new Cart();

        Book book = new Book("Java Programming", "Technology", 29.99f);
        store.addMedia(book);

        DigitalVideoDisc dvdValid = new DigitalVideoDisc("The Matrix", "Action", "Lana Wachowski", 136, 19.95f);
        store.addMedia(dvdValid);

        DigitalVideoDisc dvdInvalid = new DigitalVideoDisc("Avatar 3", "Sci-Fi", "James Cameron", 0, 24.50f);
        store.addMedia(dvdInvalid);

        CompactDisc cdValid = new CompactDisc("Chill Beats", "Music", 15.00f, 0, "Various Directors", "Sơn Tùng M-TP");
        cdValid.addTrack(new Track("Track 1", 4));
        cdValid.addTrack(new Track("Track 2", 5));
        store.addMedia(cdValid);

        CompactDisc cdInvalid = new CompactDisc("Empty Album", "Music", 9.99f, 0, "No Director", "Unknown Artist");
        store.addMedia(cdInvalid);

        System.out.println("\n--- THỬ NGHIỆM PHÁT ĐĨA HỢP LỆ (THE MATRIX) ---");
        try {
            dvdValid.play();
        } catch (PlayerException e) {
            System.err.println("Gặp lỗi: " + e.getMessage());
        }

        System.out.println("\n--- THỬ NGHIỆM GÂY LỖI: PHÁT ĐĨA DVD CÓ ĐỘ DÀI = 0 ---");
        try {
            dvdInvalid.play();
        } catch (PlayerException e) {
            System.out.println("1. Kết quả getMessage(): " + e.getMessage());
            System.out.println("2. Kết quả toString(): " + e.toString());
            System.out.println("3. Kết quả printStackTrace():");
            e.printStackTrace();
            
            JOptionPane.showMessageDialog(null, 
                e.getMessage(), 
                "Player Exception Alert", 
                JOptionPane.ERROR_MESSAGE);
        }

        System.out.println("\n--- THỬ NGHIỆM GÂY LỖI: PHÁT ĐĨA CD KHÔNG CÓ TRACK NÀO ---");
        try {
            cdInvalid.play();
        } catch (PlayerException e) {
            System.out.println("1. Kết quả getMessage(): " + e.getMessage());
            System.out.println("2. Kết quả toString(): " + e.toString());
            System.out.println("3. Kết quả printStackTrace():");
            e.printStackTrace();
            
            JOptionPane.showMessageDialog(null, 
                e.getMessage(), 
                "Player Exception Alert", 
                JOptionPane.ERROR_MESSAGE);
        }

        System.out.println("\n--- KHỞI CHẠY GIAO DIỆN HỆ THỐNG GUI ---");
        new StoreScreen(store, cart);
    }
}