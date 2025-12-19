package week7;
public class Mobile
{
    String brand;
    double price;
    public Mobile(String brand,double price){
        this.brand=brand;
        this.price=price;
    }
    public void Afford(){
        if(price<20000){
            System.out.println(brand+"is affordable/Price:"+price);
        }
        else{
            System.out.println(brand+"is expensice/Price:"+price);
        }
        }
    }
