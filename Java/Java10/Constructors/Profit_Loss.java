import java.util.Scanner;

public class Profit_Loss {

  private int cp, sp;

  private Profit_Loss(){
    this.cp = 0;
    this.sp = 0;
  }

  private void input(int c, int s){
    this.cp = c;
    this.sp = s;
  }

  private void display(){
    int p=0, l=0;
    double pp=0.0d, lp=0.0d;
    System.out.println("\nCost Price: Rs."+cp);
    System.out.println("Selling Price: Rs."+sp);
    if(sp > cp){
      p = sp-cp;
      pp = (p*1.0/cp)*100.0;
      System.out.println("Profit: Rs."+p);
      System.out.println("Profit Percentage: "+pp+"%");
    }else{
      l = cp-sp;
      lp = (l*1.0/cp)*100.0;
      System.out.println("Loss: Rs."+l);
      System.out.println("Loss Percentage: "+lp+"%");
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Profit_Loss ob1 = new Profit_Loss();
    System.out.println("\nEnter the cost price: ");
    int c = sc.nextInt();
    System.out.println("Enter the selling price: ");
    int s = sc.nextInt();
    ob1.input(c, s);
    ob1.display();
    sc.close();
  }
}