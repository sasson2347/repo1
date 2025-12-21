
/**
 * Write a description of class TUTORIAL6_2DArray here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TUTORIAL6_2DArray
{
    public static void main(String[] args){
    
    int [][] matrix = {{1,2,3}, {4,5,6}, {7,8,9}, {10,11,12}};
    System.out.println(matrix.length); //length = 4; index = 4-1 = 3
    
    for(int i = 0; i < matrix.length; i++){
        for(int j = 0; j < matrix[i].length; j++){
        System.out.print(matrix[i][j]+" ");   
    }
    System.out.println();
    }
    }
}