import java.util.Scanner;
public class Scanner_hasNextBoolean{
  public static void main(String[] args) {
    boolean bool;
    Scanner sc = new Scanner(System.in);
    do{
      System.out.println("Enter a boolean value: ");
      bool = sc.nextBoolean();
      System.out.println("bool="+bool);
    }while(sc.hasNextBoolean());
    sc.close();
  }
}