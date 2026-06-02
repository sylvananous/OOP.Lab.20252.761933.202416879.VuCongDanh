package hust.soict.dsai.aims.media;

import hust.soict.dsai.aims.exception.PlayerException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class CompactDisc extends Media implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<>();

    public CompactDisc(String title, String category, float cost, int length, String director, String artist) {
        super(title, category, cost);
        this.artist = artist;
    }

    public String getArtist() { return artist; }

    public void addTrack(Track track) {
        if (!tracks.contains(track)) {
            tracks.add(track);
        }
    }

    public void removeTrack(Track track) {
        if (tracks.contains(track)) {
            tracks.remove(track);
        }
    }

    public int getLength() {
        int total = 0;
        for (Track track : tracks) {
            total += track.getLength();
        }
        return total;
    }

    @Override
    public void play() throws PlayerException {
        if (this.getLength() <= 0) {
            throw new PlayerException("LỖI: CD '" + this.getTitle() + "' không có track nào hoặc tổng độ dài <= 0!");
        }
        
        System.out.println("Đang phát CD của ca sĩ: " + this.getArtist() + " - Tên CD: " + this.getTitle());
        
        for (Track track : tracks) {
            try {
                track.play();
            } catch (PlayerException e) {
                System.out.println("Lỗi khi phát track: " + e.getMessage());
                System.out.println("toString(): " + e.toString());
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, e.getMessage(), "Track Error", JOptionPane.ERROR_MESSAGE);
                throw e;
            }
        }
    }
}