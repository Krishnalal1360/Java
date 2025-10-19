import java.util.Scanner;
public class Scanner_hasNextShort{
  public static void main(String[] args) {
    short s;
    Scanner sc = new Scanner(System.in);
    do{
      System.out.println("Enter a short value: ");
      s = sc.nextShort();
      System.out.println("s="+s);
    }while(sc.hasNextShort());
    sc.close();
  }
}