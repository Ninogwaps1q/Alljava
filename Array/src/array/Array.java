
package array;

import java.util.Scanner;
public class Array {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner inp = new Scanner(System.in);
        
        String[] name = new String[100];
        int[] age = new int[100];
        String[] status = new String[100];
        String[] vote = new String[100];
        
        System.out.print("Enter no. of people: ");
        int num = inp.nextInt();
        
        int x;
        
        for(x = 0; x < num; x++){
            System.out.println("Details of person " +(x+1)+ " :");
            System.out.print("Name: ");
            name[x] = inp.next();
            
            System.out.print("Age: ");
            age[x] = inp.nextInt();
            
            System.out.print("Status: ");
            status[x] = inp.next();
            
            if(18 <= age[x]){
                vote[x] = "legiteble";
            }else{
                vote[x] = "non-legitable";
         }
            
        }
        
       
        
        System.out.println("-------------------------------------------");
        System.out.println("no. \t| Name \t| Age \t| Status \t| Voting |");
        for(x = 0; x <num; x++){
            System.out.println((x+1)+ "\t|" +name[x]+ "\t|" +age[x]+ "\t|" +status[x]+ "\t\t|" +vote[x]+ "|");
        }
        
    }
    
}
