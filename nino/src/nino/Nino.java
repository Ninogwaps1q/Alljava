
package nino;

import java.util.Scanner;

public class Nino {
    
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        
        System.out.println("Enter your age");
        int age = inp.nextInt();
        
        if(age > 17){
            System.out.println("you are allow to vote");
        }else {
            System.out.println("Ypur are not allow to vote");
        }
                
    }
    
}
