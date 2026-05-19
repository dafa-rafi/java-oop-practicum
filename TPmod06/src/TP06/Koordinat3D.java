/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package TP06;

/**
 *
 * @author Dafa Rafiansyah
 */
public class Koordinat3D extends Koordinat{
    private int z;

    public Koordinat3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    public int getZ() {
        return z;
    }
    
    public double hitungJarak(Koordinat3D k) {
        double a = Math.pow(Double.valueOf(super.getX())-k.getX(),2);
        double b = Math.pow(Double.valueOf(super.getY())-k.getY(),2);
        double c = Math.pow(Double.valueOf(this.z-k.z),2);
        double hasil = Math.sqrt(a+b+c);
        return hasil;
    }
}
