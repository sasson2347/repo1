
/**
 * Write a description of class TUTORIAL4_SWITCH here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TUTORIAL4_SWITCH
{
    public static void main(String[] args){
    
        int choice = 1; //[1,2,3]
        switch(choice){
        
            case 1: 
                System.out.println("Drink : Pepsi");
                break;
            case 2:
                System.out.println("Drink : Coke");
                break;
            case 3: 
                System.out.println("Drink : Fanta");
                break;
            default:
                System.out.println("Invalid Choice");
        }
    }
}