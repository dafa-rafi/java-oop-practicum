/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package art;
import job.Artist;
/**
 *
 * @author acer
 */
public class Song {
    private String title;
    private Artist artist;
    private String release;
    public void setTitle(String title){
        this.title = title;
    }
    
    public void setArtist(Artist artist){
        this.artist = artist;
    }
    
    public void setRelease(String release){
        this.release = release;
    }
    
    public String getTitle(){
        return this.title;
    }
    
    public Artist getArtist(){
        return this.artist;
    }
    
    public String getRelease(){
        return this.release;
    }
    public Song(String title, Artist artist, String _release){
        setTitle(title);
        setArtist(artist);
        String month2 = null;
        String[] birthdate2 = _release.split("-");
        int day = Integer.parseInt(birthdate2[2]);
        int month = Integer.parseInt(birthdate2[1]); 
        int year = Integer.parseInt(birthdate2[0]);
        switch (month) {
            case 1:
                month2 = "Januari";
                break;
            case 2:
                month2 = "Februari";
                break;
            case 3:
                month2 = "Maret";
                break;
            case 4:
                month2 = "April";
                break;
            case 5:
                month2 = "Mei";
                break;
            case 6:
                month2 = "Juni";
                break;
            case 7:
                month2 = "Juli";
                break;
            case 8:
                month2 = "Agustus";
                break;
            case 9:
                month2 = "September";
                break;
            case 10:
                month2 = "Oktober";
                break;
            case 11:
                month2 = "November";
                break;
            case 12:
                month2 = "Desember";
                break;
            default:
                break;
        }
        String day2 = Integer.toString(day);
        setRelease(day2 + " " + month2 + " " + birthdate2[0]);
    }
    public int getAge(){
        String[] birthdate = artist.getBirthdate().split(" ");
        int day_born = Integer.parseInt(birthdate[0]);
        int year_born = Integer.parseInt(birthdate[2]);       
        
        int month_born = 0;
        switch (birthdate[1]) {
            case "Januari":
                month_born = 1;
                break;
            case "Februari":
                month_born = 2;
                break;
            case "Maret":
                month_born = 3;
                break;
            case "April":
                month_born = 4;
                break;
            case "Mei":
                month_born = 5;
                break;
            case "Juni":
                month_born = 6;
                break;
            case "Juli":
                month_born = 7;
                break;
            case "Agustus":
                month_born = 8;
                break;
            case "September":
                month_born = 9;
                break;
            case "Oktober":
                month_born = 10;
                break;
            case "November":
                month_born = 11;
                break;
            case "Desember":
                month_born = 12;
                break;
            default:
                break;
        }
        
        String[] release = getRelease().split(" ");
        int day_rl= Integer.parseInt(release[0]);
        int month_rl = 0;
        int year_rl = Integer.parseInt(release[2]);       
        int age = year_rl - year_born;
        
        switch (release[1]) {
            case "Januari":
                month_rl = 1;
                break;
            case "Februari":
                month_rl = 2;
                break;
            case "Maret":
                month_rl = 3;
                break;
            case "April":
                month_rl = 4;
                break;
            case "Mei":
                month_rl = 5;
                break;
            case "Juni":
                month_rl = 6;
                break;
            case "Juli":
                month_rl = 7;
                break;
            case "Agustus":
                month_rl = 8;
                break;
            case "September":
                month_rl = 9;
                break;
            case "Oktober":
                month_rl = 10;
                break;
            case "November":
                month_rl = 11;
                break;
            case "Desember":
                month_rl = 12;
                break;
            default:
                break;
        }
        if (month_born == month_rl){
            if (day_rl < day_born){
                age = age - 1;
            }
        }else if (month_rl < month_born){
            age = age - 1;
        }      
        return age;
    }
    public void displayInfo(){
        System.out.println("Title   : " + getTitle());
        System.out.println("Artist  : " + getArtist().getName());
        System.out.println("Release : " + getRelease());
        System.out.println("Artist age is " + getAge() + " when song released");
        System.out.println("");
    }
}
