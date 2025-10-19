import java.util.Scanner;
public class Discount {
  public static void main(String[] args) {
    double tc=0.0d, d=0.0d, amt=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter total cost: ");
    tc=sc.nextDouble();
    if(tc<=2000){
      d=0.5d;
      amt=tc-(d*tc);
      System.out.println("Wall Clock");
    }else if(tc>2001 && tc<=5000){
      d=0.10;
      amt=tc-(d*tc);
      System.out.println("School Bag");
    }else if(tc>5001 && tc<=10000){
      d=0.15;
      amt=tc-(d*tc);
      System.out.println("Electric Iron");
    }else{
      d=0.20;
      amt=tc-(d*tc);
      System.out.println("Wrist Watch");
    }
    System.out.println("Discount: "+d*100+"%");
    System.out.println("Amount: Rs."+amt);
    sc.close();
  }
}
