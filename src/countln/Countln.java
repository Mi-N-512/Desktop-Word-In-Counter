/*Contributor 08/07/21
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package countln;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Countln {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
              String stg = JOptionPane.showInputDialog ("Enter a sentence");
         
         int count = 0;
         stg = " " + stg + " "; //add spaces on both sides of the sentence in case it starts or ends with 'in'
         for (int i = 0 ; i < stg.length()-4; i++) // the loop must run 4 less as we are checking substring(i,i+4)
         {
            if (stg.substring(i,i+4).equalsIgnoreCase(" in "))
               count++;
         }
         System.out.println ("The number of times ' in ' appeared " + count + " times");
      
    }
    
}
