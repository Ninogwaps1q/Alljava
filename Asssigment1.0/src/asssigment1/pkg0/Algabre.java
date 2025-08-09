
package asssigment1.pkg0;

import java.util.Scanner;

/**
 *
 * @author Nino
 */
public class Algabre {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner s = new Scanner(System.in);
        
        String mesNum;
        
        System.out.print("Enter a number: ");
        int number = s.nextInt();
        
        System.out.println("");
        
        if(number < 0){
            mesNum = +number+ " is a negative number";
        }else if(number > 0){
            mesNum = +number+ " is a positive number";
        }else{
            mesNum = "Inputted number Zero";
        }
        
        System.out.println(mesNum);
        
    }
    
}
