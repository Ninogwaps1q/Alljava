
package assigment1;

import java.util.Scanner;


public class Manabat {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Scanner inp = new Scanner(System.in);
        
        String name;
        float snce, hsty, math, soc, art;
                
        System.out.print("Enter name: ");
        name = inp.nextLine();
        
        System.out.print("Enter marks in Science: ");
        snce = inp.nextFloat();
        
        System.out.print("Enter marks in History: ");
        hsty = inp.nextFloat();
        
        System.out.print("Enter marks in Math: ");
        math = inp.nextFloat();
        
        System.out.print("Enter marks in Soc: ");
        soc = inp.nextFloat();
        
        System.out.print("Enter marks in Arts: ");
        art = inp.nextFloat();
        
        float total = snce + hsty + math + soc + art;
        float ave = total / 5;
        
        System.out.println("\nTotal marks: " + total);
        System.out.println("total percentage: " + ave);
        
        if(ave > 100){
            System.out.println("Invalid grade, Try again");
        }else if(ave <= 100 && ave >= 91){
            System.out.println("Remarks: Excellent");
        }else if(ave < 91 && ave >= 86){
            System.out.println("Remarks: Very good");
        }else if(ave < 86 && ave >= 81){
            System.out.println("Remarks: Good");
        }else if(ave < 81 && ave >= 76){
            System.out.println("Remarks: Fair");
        }else if(ave < 76 && ave >= 71){
            System.out.println("Remarks: Poor");
        }else{
            System.out.println("Remarks: Fail");
        }
        
        System.out.println("");
        
        if(ave <= 100 && ave >= 70){
            System.out.println("Congrats " + name + " you Passed.");
        }else{
            System.out.println("Sorry " + name + " you Fail, Try Again.");
        }
        
    }
    
}
