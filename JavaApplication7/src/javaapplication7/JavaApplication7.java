/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication7;

import java.util.Scanner;
/**
 *
 * @author Nino
 */
public class JavaApplication7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner inp = new Scanner(System.in);
        
        int age;
            do{
                System.out.print("Enter your name: ");
                String name = inp.next();
                System.out.print("Enter your age: ");
                age = inp.nextInt();

                if(age > 17){
                    System.out.println("Hello " +name +" You are allow to vote this year");
                }else{
                    System.out.println("Hello " + name+ " You are not allow to vote this year");
                }
                 System.out.println("Your age is " + age + " Please try again");
            }while(age < 18);
           
    }
    
}
