import java.util.Scanner;
public class Scanner_hasNextDouble{
  public static void main(String[] args) {
    double d;
    Scanner sc = new Scanner(System.in);
    do{
      System.out.println("Enter a double value: ");
      d = sc.nextDouble();
      System.out.println("d="+d);
    }while(sc.hasNextDouble());
    sc.close();
  }
}