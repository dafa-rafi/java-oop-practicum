/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tp_mod_.pkg02._1301213290_dafa.rafiansyah;

/**
 *
 * @author acer
 */
import java.util.Scanner;
public class TP_MOD_02_1301213290_DafaRafiansyah {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan integer");
        int n = input.nextInt();
        outputFibonacci(n);
    }
    public static void outputFibonacci(int n) {
        int a = 1;
        int b = 1;
        int counter = 0;
        while (counter < n) {
            System.out.print(a + " ");
            int c = b + a;
            a = b;
            b = c;
            counter = counter + 1;
        }
    }
}
