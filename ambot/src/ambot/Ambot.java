/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ambot;

import java.util.Scanner;

import bank.bangking;

public class Ambot {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner inp = new Scanner(System.in);
                
        System.out.println("welcome");
        
        System.out.println("1. banking");
        
        System.out.print("Choose an option: ");
        int option = inp.nextInt();
        
        switch(option){
            
            case 1:
                bangking bank = new bangking();
                
                System.out.print("Enter bAccnum: ");
                int acc = inp.nextInt();
                
                System.out.print("Enter pin: ");
                int pin = inp.nextInt();
                
                if(bank.virify(acc, pin)){
                    System.out.println("LOGIN SUCCESS");
                }else{
                    System.out.println("FAILED");
                }
            break;
        }
    }
    
}
