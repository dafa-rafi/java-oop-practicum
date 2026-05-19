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
public class KoordinatLingkaran extends Koordinat{
    private double r;

    public KoordinatLingkaran(int x, int y, double r) {
        super(x, y);
        this.r = r;
    }

    public void setR(double r) {
        this.r = r;
    }

    public double getR() {
        return r;
    }
    
    public boolean isBersinggungan(KoordinatLingkaran k) {
        boolean singgung = KoordinatLingkaran.super.hitungJarak(k) <= this.r + k.r;
        return singgung;
    }
}
