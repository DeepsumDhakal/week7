package week7;

    public class MainCLASS
{
    public static void main(String[] args)
    {
 
        Laptop l1 = new Laptop("Dell", 8, 75000);
        Laptop l2 = new Laptop("HP", 16, 95000);
        Laptop l3 = new Laptop("Lenovo", 12, 85000);

        System.out.println("Laptop with RAM greater than 8GB:");

        if(l1.RAM > 8)
            l1.display();

        if(l2.RAM > 8)
            l2.display();

        if(l3.RAM > 8)
            l3.display();
            
            Mobile m1=new Mobile("Samsung",15000.0);
    Mobile m2=new Mobile("iPhone",85000.0);
    Mobile m3=new Mobile("Redmi",12000.0);
    System.out.println("Result");
    m1.Afford();
    m2.Afford();
    m3.Afford();

    }
    
}


