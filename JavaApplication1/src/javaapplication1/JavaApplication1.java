/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication1;
import java.util.Scanner;
/**
 *
 * @author Nino
 */
public class JavaApplication1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = inp.next();
        desplay(name);
    }
    public static void desplay(String name){
        System.out.println("Hi your " + name + " you are the greate singer");
    }
    
}
