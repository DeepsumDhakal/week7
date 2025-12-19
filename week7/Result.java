package week7;
public class Result
{
  double subject1,subject2,subject3;
  public Result(double s1,double s2,double s3){
      this.subject1=s1;
      this.subject2=s2;
      this.subject3=s3;
  }
  public double total(){
      return subject1+subject2+subject3;
  }
  public double Percent()
  {
      double t=total();
      return (t/300)*100;
  }
  public void display(){
      System.out.println("Subject 1:"+subject1);
      System.out.println("Subject 2:"+subject2);
      System.out.println("Suject 3:"+subject3);
      System.out.println("Total marks:"+total());
      System.out.println("Percentage:"+Percent()+"%");
  }
}
