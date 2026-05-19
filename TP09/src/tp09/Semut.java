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
public class Semut extends Serangga{

    public Semut(String warna, Koordinat k) {
        super(warna, k);
    }
    
    @Override
    public void gerak(Koordinat k){
        super.setPosisi(k);
    }
    @Override
    public void info(){
        System.out.println("Posisi Semut    : X = " + super.getPosisi().getX());
        System.out.println("                : Y = " + super.getPosisi().getY());
    }
}
