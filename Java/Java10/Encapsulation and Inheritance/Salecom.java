import java.util.Scanner;

class sales{
  
  private double sal=0.0d, com=0.0d;

  public void input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter sales: ");
    sal = sc.nextDouble();
  }

  public void commission(){
    if(sal <= 1000){
      com = 0.05*sal;
    }else if((sal > 1000) && (sal <= 2000)){
      com = 0.10*sal;
    }else{
      com = 0.15*sal;
    }
  }

  public void display(){
    System.out.println("\nSales: Rs."+sal);
    System.out.println("Commission: Rs."+com);
  }

}

public class Salecom extends sales{
  public static void main(String[] args) {
    Salecom ob1 = new Salecom();
    ob1.input();
    ob1.commission();
    ob1.display();
    Salecom ob2 = new Salecom();
    ob2.input();
    ob2.commission();
    ob2.display();
    Salecom ob3 = new Salecom();
    ob3.input();
    ob3.commission();
    ob3.display();
  }
}