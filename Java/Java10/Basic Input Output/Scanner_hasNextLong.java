import java.util.Scanner;
public class Scanner_hasNextLong{
  public static void main(String[] args) {
    long l;
    Scanner sc = new Scanner(System.in);
    do{
      System.out.println("Enter a long value: ");
      l = sc.nextLong();
      System.out.println("l="+l);
    }while(sc.hasNextLong());
    sc.close();
  }
}