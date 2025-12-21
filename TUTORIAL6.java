
/**
 * Write a description of class TUTORIAL6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TUTORIAL6
{
    public static void main (String[] args){
    
        int [] age; //declaration of array
        age = new int[5]; //construction of array
        System.out.println(age.length); //finding length of array
        
        //first index = 0 , last index = length - 1
    
        age[0] = 1;
        age[1] = 2;
        age[2] = 3;
        age[3] = 4;
        age[4] = 5;
        
        int[] agr = {5,10,15,20,25}; //all in one
        
        int sum = 0;
        for(int i = 0 ; i < 5; i++){
        sum = sum + agr[i];
        }
        System.out.println(sum);
        
        for(int i = agr.length-1; i >= 0; i--){
        System.out.println(agr[i]);
        }
    }
    
}