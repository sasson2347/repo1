package week7;

public class tutorial7main
{
    public static void main(String[] args){
        Student s1 = new Student();
        s1.collegeId = "np014lkd";
        s1.name = "sasson chaudhary";
        s1.age = 17;
        s1.study();
        
        System.out.println(s1.collegeId);
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println();
        Student s2 = new Student();
        s2.collegeId = "np013jheg";
        s2.name = "Sujen deuja";
        s2.age = 18;
        s2.laugh();
        
        System.out.println(s2.collegeId);
        System.out.println(s2.name);
        System.out.println(s2.age);
        System.out.println();
        
        Car c1 = new Car();
        c1.color = "Red";
        c1.model = "Corolla";
        c1.price = "500000";
        c1.brand = "Toyota";
        
        System.out.println(c1.color);
        System.out.println(c1.model);
        System.out.println(c1.price);
        System.out.println(c1.brand);
        c1.drive();
    }
}