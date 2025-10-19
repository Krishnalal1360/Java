import java.util.Scanner;
public class Profit_Loss {
  public static void main(String[] args) {
    double sp=0.0d, cp=0.0d, p=0.0d, l=0.0d, pp=0.0d, lp=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Cost Price: ");
    cp=sc.nextInt();
    System.out.println("Enter Selling Price: ");
    sp=sc.nextInt();
    if(sp>cp){
      p=sp-cp;
      System.out.println("Profit = "+p);
      pp=(p/cp)*100.0;
      System.out.println("Profit % = "+pp);
    }
    else if(cp>sp){
      l=cp-sp;
      System.out.println("Loss = "+l);
      lp=(l/cp)*100.0;
      System.out.println("Loss % = "+lp);
    }
    else{
      System.out.println("Neither Profit nor Loss!");
    }
    sc.close();
  }
}
