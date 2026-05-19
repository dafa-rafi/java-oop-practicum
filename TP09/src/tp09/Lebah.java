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
public class Lebah extends Serangga{

    public Lebah(String warna, Koordinat3D k) {
        super(warna, k);
    }
    
    @Override
    public void gerak(Koordinat k) {
       Koordinat3D temp = (Koordinat3D) k;
       super.setPosisi(temp); 
    }
    
    @Override
    public void info(){
        Koordinat3D temp = (Koordinat3D) super.getPosisi();
        System.out.println("Posisi Lebah    : X = " + temp.getX());
        System.out.println("                : Y = " + temp.getY());
        System.out.println("                : Z = " + temp.getZ());
    }
}
