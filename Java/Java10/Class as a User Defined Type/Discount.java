import java.util.Scanner;
public class Discount {

  private String n="";
  private int c=0;
  private double dc=0.0d;

  private void input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter name: ");
    n = sc.nextLine();
    System.out.println("Enter cost of the article: ");
    c = sc.nextInt();
  }

  private void cal(){
    if(c <= 5000){
      dc = 0.0;
    }else if((c > 5000) && (c <= 10000)){
      dc = 0.10*c;
    }else if((c > 10000) && (c <= 15000)){
      dc = 0.15*c;
    }else{
      dc = 0.20*c;
    }
  }

  private void display(){
    System.out.println("\nName: "+n);
    System.out.println("Article cost: Rs."+c);
    System.out.println("Discount cost: Rs."+dc);
    System.out.println("Amount after discount: Rs."+(c-dc));
  }

  public static void main(String[] args) {
    Discount ob1 = new Discount();
    ob1.input();
    ob1.cal();
    ob1.display();
    Discount ob2 = new Discount();
    ob2.input();
    ob2.cal();
    ob2.display();
    Discount ob3 = new Discount();
    ob3.input();
    ob3.cal();
    ob3.display();
    Discount ob4 = new Discount();
    ob4.input();
    ob4.cal();
    ob4.display();
  }
}