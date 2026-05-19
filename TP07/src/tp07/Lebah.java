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
public class Lebah extends Serangga implements BisaTerbang{
    Koordinat3D posisi;

    public Lebah(String warna, int x, int y, int z) {
        super(warna);
        this.posisi = new Koordinat3D(x, y ,z);
    }
    
    @Override
    public void terbang(int x, int y, int z){
        this.posisi.setX(this.posisi.getX()+x);
        this.posisi.setY(this.posisi.getY()+y);
        this.posisi.setZ(this.posisi.getZ()+z);
    }
    
    @Override
    public void gerak(int axis[]){
        this.posisi.setX(axis[0]);
        this.posisi.setY(axis[1]);
        this.posisi.setZ(axis[2]);
    }
    
    @Override
    public void info(){
        System.out.println("Posisi Lebah: X = "+this.posisi.getX());
        System.out.println("              Y = "+this.posisi.getY());
        System.out.println("              Z = "+this.posisi.getZ());
    }
            
}
