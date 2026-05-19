/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tp07;

/**
 *
 * @author acer
 */
public class Semut extends Serangga{
    Koordinat posisi;

    public Semut(String warna, int x, int y) {
        super(warna);
        this.posisi = new Koordinat(x,y);
    }
    
    @Override
    public void gerak(int axis[]){
        this.posisi.setX(axis[0]);
        this.posisi.setY(axis[1]);
    }
    
    @Override
    public void info(){
        System.out.println("Posisi Semut: X = "+ this.posisi.getX());
        System.out.println("              Y = "+ this.posisi.getY());
    }
}
