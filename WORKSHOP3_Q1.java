
/**
 * Write a description of class WORKSHOP3_Q1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WORKSHOP3_Q1
{
    public static void main (String[] args){
    
        int a = 10;
        int b = 5;
        
        //Arithmetic operator
        
        int sum = a + b;
        int diff = a - b;
        int mult = a * b;
        int div = a / 2;
        
        System.out.println("Sum = "+sum+ "\tDifference = "+diff+ "\tMultiplication = "+mult+ "\tDivision = "+div);
        
        //unary operator
        
        System.out.println(++a);
        System.out.println(a++);
        
        //relational operator
        
        System.out.println(a > b);
        System.out.println(a != b);
        
        //logical operator
        
        System.out.println(a > b && a != b);
        
        //ternary operator
        
        String isValid = (a > b) ? "A is greater than B" : "B is greater than A";
        System.out.println(isValid);
        
    }
}