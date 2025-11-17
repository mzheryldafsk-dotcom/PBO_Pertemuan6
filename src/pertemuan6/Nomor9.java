/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pertemuan6;

/**
 *

 */
public class Nomor9 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        int[] age = {12, 4, 5, 2, 6};
    
        System.out.println("===Cara ke 1===");
        for (int i = 0; i < age.length; i++) {
            System.out.println(age[i]);
        }
    
        System.out.println("===Cara ke 2===");
        for (int a : age) {
           System.out.println(a);
        }
    }
    
}