
package all.practice;

import java.util.Scanner;

public class AllPractice {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner inp = new Scanner(System.in);
        
        String sName[] = new String[10];
       
        System.out.println("Enter number of student: ");
        int sNum = inp.nextInt();
       
        
        for(int x = 0; x < sNum; x++){
            System.out.print("Enter student name " + (x +1)+ ": ");
            sName[x] = inp.next();
        }
        
        System.out.println("\n---result student name---");
        for(int x = 0; x < sNum; x++){
            System.out.println((x + 1)+ ". " +sName[x]);
        }
       
       
       
    }
  
}
