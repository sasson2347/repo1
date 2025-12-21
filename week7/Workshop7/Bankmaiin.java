package week7.Workshop7;


/**
 * Write a description of class Bankmaiin here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Bankmaiin
{
    public static void main(String[] args){
    BankAccount acc1 = new BankAccount(101, "John", 50000);
    BankAccount acc2 = new BankAccount(102, "Jane", 40000);
    
    acc1.deposit(3000);
    acc1.withdraw(5000);
    
    acc2.deposit(6000);
    acc2.withdraw(6700);
    
    acc1.display();
    acc2.display();
    }
}