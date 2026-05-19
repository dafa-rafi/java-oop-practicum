/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package job;

/**
 *
 * @author acer
 */
public class Artist {
    private String name;
    private String birthdate;
    public void setName(String name){
        this.name = name;
    }
    public void setBirthdate(String birthdate){
        this.birthdate = birthdate;
    }
    public String getName(){
        return this.name;
    }
    public String getBirthdate(){
        return this.birthdate;
    }
    public int getAge(){
        int day = 8;
        int month = 10;
        int year = 2023;
        
        String[] birthdate = this.birthdate.split(" ");
        int day_born = Integer.parseInt(birthdate[0]);
        int year_born = Integer.parseInt(birthdate[2]);       
        int age = year - year_born;
        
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
        if (month == month_born){
            if (day_born < day){
                age = age - 1;
            }
        }else if (month_born < month){
            age = age - 1;
        }        
        return age;
    }
    
    public Artist(String name, String _birthdate){
        setName(name);
        String month2 = null;    
        String[] birthdate2 = _birthdate.split("-");
        int month = Integer.parseInt(birthdate2[1]);
        int year = Integer.parseInt(birthdate2[0]);
        int day = Integer.parseInt(birthdate2[2]);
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
        setBirthdate(day2 + " " + month2 + " " + birthdate2[0]);
    }
    
    public void displayInfo(){
        System.out.println("Artist name : " + getName());
        System.out.println("Birthdate   : " + getBirthdate());
        System.out.println("Age         : " + getAge());
        System.out.println("");
    }

}    

