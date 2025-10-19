import java.util.Scanner;
public class Scanner_hasNextInt{
  public static void main(String[] args) {
    int i;
    Scanner sc = new Scanner(System.in);
    do{
      System.out.println("Enter a int value: ");
      i = sc.nextInt();
      System.out.println("i="+i);
    }while(sc.hasNextInt());
    sc.close();
  }
}