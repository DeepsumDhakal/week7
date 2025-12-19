package week7;
public class Rectangle
{
   int l,b;
   int Area()
   {
       return l*b;
   }
   void display()
   {
       System.out.println("Length:"+l);
       System.out.println("Breadth:"+b);
       System.out.println("Area:"+Area());
       System.out.println();
    }
}
