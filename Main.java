
/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
    public static void main (String[] args){
        student s1= new student();
        
        
        s1.collegeId="np01cp4s";
        s1.name="sandesh";
        s1.age=22;
        
        System.out.println(s1.collegeId);
        System.out.println(s1.name);
        System.out.println(s1.age);
        
        student s2= new student();
        s2.collegeId="np01cp3a";
        s2.name="sagar";
        s2.age=25;
        
        student s3= new student();
        s3.collegeId="np01cp4b";
        s3.name="simran";
        s3.age=20;
        
        house h1= new house();
        h1.houseId="442sl";
        h1.location="bhaktapur";
        h1.colour="grey";
        h1.name="setobangla";
        
        
        house h2= new house();
        h2.houseId="332sl";
        h2.location="lalitpur";
        h2.colour="blue";
        h2.name="ratobangla";
        
        System.out.println(h1.houseId);
        System.out.println(h1.location);
        System.out.println(h1.colour);
        System.out.println(h1.name);
        
        
        System.out.println(h2.houseId);
        System.out.println(h2.location);
        System.out.println(h2.colour);
        System.out.println(h2.name);
        
        //book
        Book b1=new Book();
        b1.title="harrypotter";
        b1.author="jkrowling";
        b1.price=5550;
        
        System.out.println(b1.title);
        System.out.println(b1.author);
        System.out.println(b1.price);
        
        Book b2=new Book();
        b2.title="1984";
        b2.author="georgeorwell";
        b2.price=4500;
        
        System.out.println(b2.title);
        System.out.println(b2.author);
        System.out.println(b2.price);
        
    //rectangle
    Rectangle r1=new Rectangle();
    r1.length=60;
    r1.breadth=40;
    
    
    System.out.println(r1.length);
    System.out.println(r1.breadth);
    r1.area();
    
    Rectangle r2=new Rectangle();
    r2.length=80;
    r2.breadth=60;
    
    
    System.out.println(r2.length);
    System.out.println(r2.breadth);
    r2.area();
    
    //laptop
    laptop l1= new laptop("acer",8,90000);
        laptop l2= new laptop("Dell",16,60000);
        laptop l3= new laptop("Lenovo",16,400000);
        l1.check();
        l2.check();
        l2.check();
    
    //employee
    Employee e1=new Employee();
        e1.employeeID="np01";
        e1.name="Aryan";
        e1.salary=50000;
        System.out.println(e1.employeeID);
        System.out.println(e1.name);
        System.out.println(e1.salary);
       
        Employee e2=new Employee();
        e2.employeeID="np01";
        e2.name="Aryan";
        e2.salary=50000;
        System.out.println(e2.employeeID);
        System.out.println(e2.name);
        System.out.println(e2.salary);
       
        Employee e3=new Employee();
        e3.employeeID="np01";
        e3.name="Aryan";
        e3.salary=50000;
        System.out.println(e3.employeeID);
        System.out.println(e3.name);
        System.out.println(e3.salary);
        System.out.println("\n");
        System.out.println("The details of employee with highest salay :");
        if(e1.salary>e2.salary && e1.salary>e3.salary)
        {
           e1.detail();
        }
        else if(e2.salary>e3.salary && e2.salary>e3.salary)
        {
           e2.detail();
        }
        else
        {
            e3.detail();
        }
        

         
    //mobile
    mobile m1=new mobile("iphone11",80000);
    System.out.println(m1.brand);
    System.out.println(m1.price);
    m1.isaffordable();
    
    mobile m2=new mobile("Nokia",30000);
    System.out.println(m2.brand);
    System.out.println(m2.price);
    m2.isaffordable();
    
    mobile m3=new mobile("samsung",60000);
    System.out.println(m3.brand);
    System.out.println(m3.price);
    m3.isaffordable();
    
    //result
    result sub1=new result(90,40,50);
        result sub2=new result(70,30,40);
        result sub3=new result(50,40,90);
        sub1.subject();
        sub2.subject();
        sub3.subject();
        
    // BankAccount
    BankAccount acc1= new BankAccount(202,"Ram",6000);
    BankAccount acc2= new BankAccount(203,"Rohan",6000);
        acc1.deposit();
        acc1.withdraw();
        acc2.deposit();
        acc2.withdraw();
    
        
        
        
    }       
}