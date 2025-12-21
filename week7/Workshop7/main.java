package week7.Workshop7;


/**
 * Write a description of class book here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class main
{
    public static void main(String[] args){
        book a1 = new book();
        a1.title = "The Lord of the Rings";
        a1.author = "JRR Tolkien";
        a1.price = 800;
        System.out.println(a1.title);
        System.out.println(a1.author);
        System.out.println(a1.price);
        System.out.println();
        
        book a2 = new book();
        a2.title = "The Great Gatsby";
        a2.author = "F Scott Fitzgerald";
        a2.price = 750;
        System.out.println(a2.title);
        System.out.println(a2.author);
        System.out.println(a2.price);
        System.out.println();
        
        Rectangle r1 = new Rectangle();
        r1.length = 2;
        r1.breadth = 4;
        int area1 = r1.length * r1.breadth;
        System.out.println("L = "+r1.length);
        System.out.println("B = "+r1.breadth);
        System.out.println("Area = "+area1);
        System.out.println();
        
        Rectangle r2 = new Rectangle();
        r2.length = 3;
        r2.breadth = 6;
        int area2 = r2.length * r2.breadth;
        System.out.println("L = "+r1.length);
        System.out.println("B = "+r1.breadth);
        System.out.println("Area = "+area2);
        System.out.println();
        
        Employee e1 = new Employee();
        e1.id = 101;
        e1.name = "John Doe";
        e1.salary = 40000;
        System.out.println("Employee ID : "+e1.id);
        System.out.println("Employee Name : "+e1.name);
        System.out.println("Salary : "+e1.salary);
        System.out.println();
        
        Employee e2 = new Employee();
        e2.id = 102;
        e2.name = "Jane Doe";
        e2.salary = 45000;
        System.out.println("Employee ID : "+e2.id);
        System.out.println("Employee Name : "+e2.name);
        System.out.println("Salary : "+e2.salary);
        System.out.println();
        
        Employee e3 = new Employee();
        e3.id = 103;
        e3.name = "Sam Roberts";
        e3.salary = 35000;
        System.out.println("Employee ID : "+e3.id);
        System.out.println("Employee Name : "+e3.name);
        System.out.println("Salary : "+e3.salary);
        System.out.println();
        
        if(e1.salary > e2.salary && e1.salary > e3.salary){
        System.out.println("Highest Pay: "+e1.salary);
        }
        else if(e2.salary > e3.salary){
        System.out.println("Highest Pay: "+e2.salary);
        }
        else{
        System.out.println("Highest Pay: "+e3.salary);
        }
        
        Laptop l1 = new Laptop("ASUS", 4, 65000);
        Laptop l2 = new Laptop("Acer", 8, 85000);
        Laptop l3 = new Laptop("Dell", 16, 120000);
        
        l1.display();
        l2.display();
        l3.display();
        
        Mobile m1 = new Mobile("Apple", 120000);
        Mobile m2 = new Mobile("Samsung", 18000);
        Mobile m3 = new Mobile ("Xiaomi", 15000);
        
        m1.isAffordable();
        m2.isAffordable();
        m3.isAffordable();
        
        Result re1 = new Result(89,83,90);
        Result re2 = new Result(91,93,95);
        re1.total();
        re2.total();
        
    }
}