
package javaapplication5;

import java.util.Scanner;

public class JavaApplication5 {

    public static void main(String[] args) {
    Scanner inp = new Scanner(System.in);
    
        System.out.print("Enter Cedit Score: ");
        int credit = inp.nextInt();
        System.out.print("Enter Annual Income: ");
        int annual = inp.nextInt();
        System.out.print("Enter Existing Debt: ");
        int debt = inp.nextInt();
        
        System.out.print("\n-------------------------------\n");
        System.out.print("LOAN APPROVAL\n");
        System.out.print("-------------------------------\n");
        
        if(credit >= 700){
            if(annual >= 300000){
               if(debt <= annual * 0.50){
                    System.out.println("Approve");
               }else{
                   System.out.println("Loan status: Rejected(Existing debt too high)");
               }
            }else{
                System.out.println("Loan staus: Rejected(income too low)");
            }
        }else{
            System.out.println("Loan status: Rejected(Credit score too low)");
        }
    }
    
}
