import java.util.Scanner;
public class Scanner_hasNextFloat{
  public static void main(String[] args) {
    float f;
    Scanner sc = new Scanner(System.in);
    do{
      System.out.println("Enter a float value: ");
      f = sc.nextFloat();
      System.out.println("f="+f);
    }while(sc.hasNextFloat());
    sc.close();
  }
}