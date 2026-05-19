/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tp11;

/**
 *
 * @author acer
 */
public class SmallIntegerException extends Exception{
    private static int total;
    
    public SmallIntegerException(String msg) {
        super(msg);
        total++;
    }
    
    public int getTotalException(){
        return total;
    }
    
    public void print(){
        System.out.println(getMessage());
    }
}

