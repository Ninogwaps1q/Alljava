/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package all.practice;

import java.util.Scanner;

/**
 *
 * @author Nino
 */
public class Day1 {
 
    public static void main(String[] args) {
        
        Scanner inp = new Scanner(System.in);
        
        System.out.println("1. view item.");
        System.out.println("2. exit.");
        
      
        
        while(true){
            
             System.out.print("Choose an option");
            int option = inp.nextInt();
            
            switch(option){
                case 1:
                    view();
                break;

                case 2:
                    exit();
                break;

            }
        }
    }
    
     public static void view(){
         System.out.println("Hello world!");
   }  
    public static int exit(){
        
        System.out.println("Hiii world");
        
        return 0;
    }
}
