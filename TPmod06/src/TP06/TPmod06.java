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
public class TPmod06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Koordinat A = new Koordinat(30, 24);
        Koordinat3D B = new Koordinat3D(20, 14, 15);
        System.out.println("hasil perhitungan jarak antara B dengan A:"+ B.hitungJarak(A));
        
        Koordinat3D C = new Koordinat3D(22, 52, 64);
        System.out.println("hasil perhitungan jarak antara B dengan C:"+ B.hitungJarak(C));
        
        KoordinatLingkaran D = new KoordinatLingkaran(70, 120, 25.5);
        KoordinatLingkaran E = new KoordinatLingkaran(50, 100, 62.5);
        System.out.println("hasil perhitungan jarak antara D dengan E:"+ D.hitungJarak(E));
        System.out.println("D dan E adalah Lingkaran bersinggungan? "+ D.isBersinggungan(E));
        
    }
    
}
