package labexercises;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class PROBLEM7 {
    
    /**
     * @param args the command line arguments 
     */
    public static void main(String[] args) {
        //multiplication table 
        
        //prompt user for input 
        System.out.println("Input a number: ");
        int number = 8;
        
        //Print multiplication table up to 10
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }
}
