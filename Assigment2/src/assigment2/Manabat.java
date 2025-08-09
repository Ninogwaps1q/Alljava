
package assigment2;
import java.util.Scanner;
/**
 *
 * @author Nino
 */
public class Manabat {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner inp = new Scanner(System.in);
      
       int num;
       
        System.out.print("Enter a number: ");
        num = inp.nextInt();
        
        if(num == 0){
            System.out.println("Inputted number is zero");
        }else if(num % 2 == 0){
            System.out.println("Inputted number is even");
        }else{
            System.out.println("Inputted number is odd");
        }
       
    }
    
}
