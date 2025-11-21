import java.util.Scanner;
/**
 * Write a description of class calc here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class calc
{
    public static void main(String[] args){
    
        Scanner input = new Scanner(System.in);
            System.out.println("Enter First Number: ");
            
            int fnum = input.nextInt();
            
            System.out.println("Enter Second Number:");
            
            int snum = input.nextInt();
            
            int add = fnum + snum;
            
            System.out.println("First number is : "+ fnum);
            System.out.println("Second number is : "+ snum);
            System.out.println("Sum = " +add);
            
        
        
    }
}