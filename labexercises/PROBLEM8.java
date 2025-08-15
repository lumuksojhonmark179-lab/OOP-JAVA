package labexercises;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class PROBLEM8 {
    
    /**
     * @param args the command line arguments 
     */
    public static void main(String[] args) {
        // Circle calculator
        
        
        double radius = 7.5;
        
        // Perimeter (Circumference) = 2 * π * r
        double perimeter = 2 * Math.PI * radius ;
        
        //Area = π * r^2
        double area = Math.PI * radius * radius;
        
        //Print the results 
        System.out.println("Perimeter is = " + perimeter);
        System.out.println("Area is = " + area);
    }
}
