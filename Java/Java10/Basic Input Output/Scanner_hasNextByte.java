import java.util.Scanner;
public class Scanner_hasNextByte{
  public static void main(String[] args) {
    byte b;
    Scanner sc = new Scanner(System.in);
    do{
      System.out.println("Enter a byte value: ");
      b = sc.nextByte();
      System.out.println("b="+b);
    }while(sc.hasNextByte());
    sc.close();
  }
}