package week7;

public class Laptop
{
    String brand;
    int RAM;
    double price;

    public Laptop(String b, int r, double p)
    {
        brand = b;
        RAM = r;
        price = p;
    }

    public void display()
    {
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + RAM + " GB");
        System.out.println("Price: " + price);
        System.out.println("-------------------");
    }
}
