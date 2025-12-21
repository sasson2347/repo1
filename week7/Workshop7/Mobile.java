package week7.Workshop7;


/**
 * Write a description of class Mobile here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Mobile
{
    String brand;
    int price;
    
    public Mobile(String brand, int price){
    this.brand = brand;
    this.price = price;
    }
    public void isAffordable(){
    if(price < 20000){
    System.out.println("Brand: "+brand);
    System.out.println("Price: Rs."+price);
    System.out.println();
    }
    else{
    System.out.println(brand+" is not affordable");
    System.out.println();
    }
    }
}