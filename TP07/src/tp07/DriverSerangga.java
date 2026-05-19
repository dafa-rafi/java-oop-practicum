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
public class DriverSerangga {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Semut S = new Semut("hitam", 60, 80);
        System.out.println("Warna Semut : "+S.getWarna());
        S.info();
        S.gerak(new int[]{70, 90});
        S.info();
        Lebah L = new Lebah("kuning", 20, 30, 40);
        System.out.println("Warna Lebah : "+S.getWarna());
        L.info();
        L.terbang(55, 65, 75);
        L.info();
        L.gerak(new int[]{25, 35, 45});
        L.info();
    }
    
}
