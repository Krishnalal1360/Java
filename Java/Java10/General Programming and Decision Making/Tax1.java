import java.util.Scanner;
public class Tax1 {
  public static void main(String[] args) {
    int g;
    double t=0.0d;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of gallons: ");
    g=sc.nextInt();
    if(g <= 45){
      t=0.0;
    }else if(g > 45 && g <= 75){
      t=475.0;
    }else if(g > 75 && g <= 125){
      t=750.0;
    }else if(g > 125 && g <= 200){
      t=1225.0;
    }else if(g > 200 && g <= 350){
      t=1650.0;
    }else{
      t=2000.0;
    }
    System.out.println("Tax: Rs."+t);
    sc.close();
  }
}