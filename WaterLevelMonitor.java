import java.util.Scanner;

public class WaterLevelMonitor
{
    public static void main(String[] args){
    
        Scanner input = new Scanner (System.in);
        System.out.println("Enter Water Level: ");
        
        double waterlvl = input.nextDouble();
        
        System.out.println("Water level is: " +waterlvl);
        
        String isValid = (waterlvl >= 1000) ? "WARNING: Water level has reached 1000L or more" : "Status : Normal";
        System.out.println(isValid);
    }
}