
/**
 * Write a description of class extraQS here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class extraQS
{
    public static void main(String[] args){
    
    
        int h = 1;
        int j = ++h; //++h = 2, j = 2, h = 2
        int k = h++; //h++ = 2, k = 2, h = 3
        int sum = h + j + k;
        System.out.println("h + j + k = " + sum); //h = 3, j = 2, k = 2
    }
}