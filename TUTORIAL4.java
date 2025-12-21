
/**
 * Write a description of class TUTORIAL4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TUTORIAL4
{
    public static void main(String[] args){
    
    int n = 25;
    
    if(n % 3 == 0 && n % 5 == 0){
    System.out.println("Number is divisible by both 3 and 5");
    }
    
    else if(n % 3 == 0 && n % 5 != 0){
    System.out.println("Divisible by 3 but not by 5");
    }
    
    else if (n % 3 != 0 && n % 5 == 0){
    System.out.println("Divisible by 5 but not by 3");
    }
    else{
    System.out.println("Not divisible by both 3 and 5");
    }
        
    }
}