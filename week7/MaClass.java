package week7;
public class MaClass
{
    public static void main(String[] args){
        Employee e1=new Employee();
        Employee e2=new Employee();
        Employee e3=new Employee();
        
        e1.id=101;
        e1.name="John";
        e1.salary=45000;
        
        e2.id=102;
        e2.name="Sara";
        e2.salary=30000;
        
        e3.id=103;
        e3.name="Chris";
        e3.salary=15000;
        
        System.out.println("Employee detail");
        e1.display();
        e2.display();
        e3.display();
        
        System.out.println("\n Highest Salary Result");
        Employee highest;
        
        if(e1.salary>=e2.salary && e1.salary >=e3.salary){
            highest=e1;
        }
        else if(e2.salary>=e1.salary && e2.salary >=e3.salary){
            highest=e2;
        }else{
            highest =e3;
        }
        highest.display();
        
        
    }
}
