import java.util.Scanner;
/**
 * Write a description of class TUTORIAL5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TUTORIAL5
{
    public static void main  (String[] args){
        long n = 1L;
        
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number");
        long a = input.nextInt();
     for (long i = 1L; i <= a; i++){
        
        n = n * i;
        }   
        System.out.println("fact = "+n);
    }
}