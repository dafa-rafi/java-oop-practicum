/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tp10;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
/**
 *
 * @author acer
 */
public class driver {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ArrayList<Email> data = new ArrayList<>();
        Iterator<Email> it;
        
        data.add(new Email(0, "dafa@gmail.com", "T1 Faker", "All roads lead to him.", LocalDate.of(2023, 11, 20), true));
        data.add(new Email(1, "dafa1@gmail.com", "Moon Halo", "May all the beauty be blessed", LocalDate.of(2022, 10, 9), true));
        data.add(new Email(2, "dafa2@gmail.com", "What should i do?", "I'm hungry", LocalDate.of(2021, 9, 2), false));
        it  = data.iterator();
        while(it.hasNext()){
            it.next().display();
        }
              
    }
    
}
