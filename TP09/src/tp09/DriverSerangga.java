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
public class DriverSerangga {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Serangga S = new Semut("merah", new Koordinat(70, 90));
        System.out.println("Warna Semut     : "+S.getWarna());
        S.info();
        S.gerak(new Koordinat(80, 100));
        S.info();
        S = new Lebah("oranye", new Koordinat3D(30, 40, 50));
        System.out.println("Warna Lebah     : "+S.getWarna());
        S.info();
        S.gerak(new Koordinat3D(45, 55, 65));
        S.info();
    }
    
}
