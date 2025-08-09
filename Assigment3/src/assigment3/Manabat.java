
package assigment3;

import java.util.Scanner;


public class Manabat {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner inp = new Scanner(System.in);
        
        int num;
        
        System.out.print("Enter a number: ");
        num = inp.nextInt();
        
        System.out.println("");
        
        if(num > 0){
            System.out.println(num + " is possitive number");
        }else if(num < 0){
            System.out.println(num + "is a negative number");
        }else{
            System.out.println("Inputted is Zero");
        }
        
        
    }
    
}
