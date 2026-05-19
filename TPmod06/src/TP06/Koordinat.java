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
public class Koordinat {
    private int x;
    private int y;
    
    public Koordinat(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
    
    public double hitungJarak(Koordinat k) {
        double a = Math.pow((this.x - k.x), 2);
        double b = Math.pow((this.y - k.y), 2);
        double hasil = Math.sqrt(a + b);
        return hasil;
    }
}
