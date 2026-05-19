/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tp09;

/**
 *
 * @author acer
 */
public abstract class Serangga {
    private Koordinat posisi;
    private String warna;

    public Serangga(String warna, Koordinat posisi) {
        this.posisi = posisi;
        this.warna = warna;
    }
    
    public abstract void gerak(Koordinat k);

    public Koordinat getPosisi() {
        return posisi;
    }

    public String getWarna() {
        return warna;
    }
    
    public abstract void info();

    public void setWarna(String warna) {
        this.warna = warna;
    }

    public void setPosisi(Koordinat posisi) {
        this.posisi = posisi;
    }
    
   
}
