/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tp11;
import java.util.*;
/**
 *
 * @author acer
 */
public class TP11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code ap1plication logic here
        Scanner input = new Scanner(System.in);
        int intInput;
        int jmlSmallIntException = 0;
        System.out.println("Small Integer Tester");
        while(true){
            try{
                System.out.print("Masukkan integer: ");
                intInput = input.nextInt();
                
                if(intInput == -99){
                    break;
                }               
                if (intInput<0){
                    System.out.println("nilai lebih kecil dari 0");
                    jmlSmallIntException++;
                    System.out.println("jumlah small int exception: "+ jmlSmallIntException);
                } else if (intInput>9){
                    System.out.println("nilai lebih besar dari 9");
                    jmlSmallIntException++;
                    System.out.println("jumlah small int exception: "+ jmlSmallIntException);
                } else {
                    System.out.println("Nilai benar");
                }
            } catch (InputMismatchException e){
                System.out.println("Input harus integer");
                break;
            }
        }
    }
    
}
