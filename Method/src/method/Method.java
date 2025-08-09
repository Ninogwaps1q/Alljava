/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package method;

import java.util.Scanner;

/**
 *
 * @author Nino
 */
public class Method {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        String name;
        System.out.print("Enter Your Name: ");
        name = inp.next();
        age();
        DisplayName(name);
    }
    
    public static void DisplayName(String name){
        System.out.println("Hi your name is " +name+ " gwapo kaau ka");
    }
    
    public static void age(){
        Scanner inp = new Scanner(System.in);
        int age;
        System.out.print("Enter Your age: ");
        age = inp.nextInt();
        DisplayAge(age);
        Desplay();
    }
    
    public static void DisplayAge(int age){
        System.out.println("Your age is " +age);
        
    }
    public static void Desplay(){
        System.out.println("hiaskdhaksd akjsdhajsdahda sd6");
    }
     
}
