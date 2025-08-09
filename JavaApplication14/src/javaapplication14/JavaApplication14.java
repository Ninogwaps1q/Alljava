/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication14;

import java.util.Scanner;

public class JavaApplication14 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = inp.next();
        disName(name);
    }
    public static void disName(String name){
        Scanner inp = new Scanner(System.in);
        System.out.println("your name is " +name);
        System.out.println("Enter your age: ");
        int age = inp.nextInt();
        disAge(name, age);
    }
    public static void disAge(String name, int age){
        System.out.println("hi " +name+ " your age is " +age);
    }
    public static void displayName(){
        Scanner inp = new Scanner(System.in);
        String name;
        System.out.println("Enter your namr: ");
        name = inp.next();
    }
    
}
