/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages2;

/**
 *
 * @author USER
 */
import java.util.Scanner;
public class Percentages2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double num1;
        double num2;
        
         System.out.println("Enter the first number:");
        num1 = input.nextDouble();
        
        System.out.println("Enter the first number:");
        num2 = input.nextDouble();
        
        computePercent(num1, num2);
        computePercent(num2, num1);
    }
    public static void computePercent(double first, 
         double second){
         double percentage;
         percentage = (first / second)*100;
         
         System.out.println(first + "is" + 
                 percentage + "% of" + second);
        
    }
}
