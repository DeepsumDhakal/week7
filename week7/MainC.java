package week7;
public class MainC
{
    public static void main(String[] args){
        Book b1=new Book();
        Book b2=new Book ();
        
        b1.title="Java";
        b1.author="James";
        b1.price=1000;
        
        b2.title="C++";
        b2.author="Guido";
        b2.price=1250;
        
        b1.display();
        b2.display();
    }
}
