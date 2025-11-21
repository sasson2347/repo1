
/**
 * Write a description of class TUTORIAL3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TUTORIAL3
{
    int qty; // instance variable 
    static int rrt; // static variable
    public static void main (String[] args){
    
        int age=18; // local variable
        
        TUTORIAL3 w1 = new TUTORIAL3();
        
        System.out.println(age);
        System.out.println(TUTORIAL3.rrt);
        System.out.println(w1.qty);
        
        // Implicit Typecasting
        
        double abc = age;
        System.out.println(abc);
        
        //Explicit Typecasting
        
        double xyz = 10.09;
        int vct = (int)xyz;
        System.out.println(vct);
        
        //Exceptions in arithmetic
        
        byte b1 = 10;
        byte b2 = 11;
        
        int sum = (byte) (b1 + b2);  //sum of variables stored in byte gives output in int unless typecasting is done
        System.out.println(sum);
        
        //exceptions happen in short and char
        
        
        //Minimum, Maximum, size, bytes
        
        System.out.println(Byte.MAX_VALUE); //maximum value
        System.out.println(Byte.MIN_VALUE); //minimum value
        System.out.println(Byte.SIZE); //bits
        System.out.println(Byte.BYTES); //bytes
        
        System.out.println(Short.MAX_VALUE); //maximum value
        System.out.println(Short.MIN_VALUE); //minimum value
        System.out.println(Short.SIZE); //bits
        System.out.println(Short.BYTES); //bytes
        
        System.out.println(Long.MAX_VALUE); //maximum value
        System.out.println(Long.MIN_VALUE); //minimum value
        System.out.println(Long.SIZE); //bits
        System.out.println(Long.BYTES); //bytes
        
        System.out.println(Integer.MAX_VALUE); //maximum value
        System.out.println(Integer.MIN_VALUE); //minimum value
        System.out.println(Integer.SIZE); //bits
        System.out.println(Integer.BYTES); //bytes
        
        System.out.println(Float.MAX_VALUE); //maximum value
        System.out.println(Float.MIN_VALUE); //minimum value
        System.out.println(Float.SIZE); //bits
        System.out.println(Float.BYTES); //bytes
        
        System.out.println(Double.MAX_VALUE); //maximum value
        System.out.println(Double.MIN_VALUE); //minimum value
        System.out.println(Double.SIZE); //bits
        System.out.println(Double.BYTES); //bytes
        
        System.out.println(Character.MAX_VALUE); //maximum value
        System.out.println(Character.MIN_VALUE); //minimum value
        System.out.println(Character.SIZE); //bits
        System.out.println(Character.BYTES); //bytes
        
        //Escape Sequence
        
        System.out.println("Hello\nWorld");
        System.out.println("She said \"hi\" ");
        
        //Unicode Escape sequence
        
        System.out.println("\u2764");
        
    }
}