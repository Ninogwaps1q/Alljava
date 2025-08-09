/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package day1.part1;
import java.util.Scanner;
/**
 *
 * @author Nino
 */
public class Day1Part1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner inp = new Scanner(System.in);
        
        System.out.print("English: ");
        double eng = inp.nextDouble();
        
        System.out.print("Math: ");
        double math = inp.nextDouble();
        
        System.out.print("Science: ");
        double science = inp.nextDouble();
        
        System.out.print("Computer: ");
        double comp = inp.nextDouble();
        
        double ave = (eng + math + science + comp ) / 4;
        
        System.out.println("");
        
        System.out.printf("Average: %.2f\n", ave);
        
        if(ave > 100){
            System.out.println("Invaled grade");
        }else if(ave >= 98){
            System.out.println("With highest Honor");
        }else if(ave >= 95){
            System.out.println("With high Honor");
        }else if(ave >= 90){
            System.out.println("With honor");
        }else if(ave >= 75){
            System.out.println("Passed");
        }else{
            System.out.println("Failed");
        }
    }
    
}
