/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tp_mod_.pkg03._1301213290_dafa.rafiansyah;

/**
 *
 * @author acer
 */

class Song {
    private String title;
    private String[] artist = new String[50];
    private int duration;
    
    public void Song(String title, String[] artist, int duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setArtist(String[] artist) {
        this.artist = artist;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }
    public String getTitle(){
        return title;
    }
    public String[] getArtist() {
        return artist;
    }
    public int getDuration() {
        return duration;
    }
}

class Album {
    private String title;
    private int year;
    private Song[] songs = new Song[50];
    
    public void Album(String title, int year, Song[] songs) {
        this.title = title;
        this.year = year;
        this.songs = songs;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public String getTitle() {
        return title;
    }
    public int getYear() {
        return year;
    }
    public void addSong(Song song) {
        int n = 0;
        
        while(n < this.songs.length && this.songs[n] != null){
            n++;
        }
        
        this.songs[n] = song;
    }
    public void displayInfo() {
        int n = -1;
        System.out.println("ALbum info");
        System.out.println("Title :" + title);
        System.out.println("Year: " + year);
        System.out.println("Song List");
        
        while(this.songs[n + 1] != null){
            n++;
        }
        
        for (int i = 0; i <= n; i++) {
            Song song = this.songs[i];
            System.out.println("Title :" + song.getTitle());
            System.out.println("Artist :" + String.join(",", song.getArtist()));
            int minutes = song.getDuration() / 60;
            int seconds = song.getDuration() % 60;
            System.out.println("Duration : " + minutes + "minutes " + seconds + "seconds");
        }
    }
}

public class TP_MOD_03_1301213290_DafaRafiansyah {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Song song1 = new Song();
        Song song2 = new Song();
        Album album = new Album();
        
        String artist1[] = {"Ado"};
        song1.setTitle("The World's Continuation");
        song1.setArtist(artist1);
        song1.setDuration(268);
        
        String artist2[] = {"SQUARE ENIX MUSIC"};
        song2.setTitle("Grandma");
        song2.setArtist(artist2);
        song2.setDuration(204);
        
        album.setTitle("Kayaknya Hits");
        album.setYear(2023);
        album.addSong(song1);
        album.addSong(song2);
        album.displayInfo();
        
    }
    
}
