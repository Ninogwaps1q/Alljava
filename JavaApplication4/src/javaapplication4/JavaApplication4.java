
package javaapplication4;
import java.util.Scanner;

/**
 *
 * @author Nino
 */
public class JavaApplication4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner inp = new Scanner(System.in);
    
         int twork = 0;
         int trate = 0;
         float tgross = 0;
         float tdeduct = 0;
         float tnet = 0;
         
        System.out.print("Enter number of employees: ");
        int num = inp.nextInt();
        
        for(int x = 1; x <= num; x++){
            
            System.out.println("Details of employee " +x);
            System.out.println("Name: ");
            String name = inp.next();
            System.out.println("Rate per hour: ");
            int rate = inp.nextInt();
            System.out.println("Hours worked: ");
            int work = inp.nextInt();
            System.out.println("Deducton: ");
            int deduct = inp.nextInt();
            System.out.println("------------------------");
            
            float gross = rate * work;
            float net = gross - deduct;
            twork += work;
            tgross += gross;
            tdeduct += deduct;
            trate += rate;
            tnet += net;
            
            System.out.println("Gross pay: " +gross);
            System.out.println("Net pay: " +net);
            System.out.println("------------------------");
        }
        
        System.out.println("---------SUMMARY--------");
        System.out.println("------------------------");
        System.out.println("No of Employees: " +num);
        System.out.println("Total Hours Worked: " +twork);
        System.out.println("Total Gross pay: " +tgross);
        System.out.println("Total deduction: " +tdeduct);
        System.out.println("Total Net pay: " +tnet);
        
        System.out.println("------------------------");
        
        System.out.println("average Rate per Hour: " +trate / num);
        System.out.println("average Gross pay: " +tgross / num);
        System.out.println("Average Net pay: " +tnet / num);
        
    }
    
}
