package hust.soict.dsai.aims.media;

import hust.soict.dsai.aims.exception.PlayerException;

public class DigitalVideoDisc extends Media implements Playable {
    private String director;
    private int length;

    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        super(title, category, cost);
        this.director = director;
        this.length = length;
    }

    public String getDirector() { return director; }
    public int getLength() { return length; }

    @Override
    public void play() throws PlayerException {
        if (this.getLength() <= 0) {
            throw new PlayerException("LỖI: DVD '" + this.getTitle() + "' có độ dài không hợp lệ (<= 0)!");
        }
        javax.swing.JOptionPane.showMessageDialog(null, "Đang phát DVD: " + this.getTitle() + "\nĐộ dài: " + this.getLength() + " phút");
    }
}