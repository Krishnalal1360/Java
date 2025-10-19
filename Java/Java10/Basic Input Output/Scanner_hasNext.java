import java.util.Scanner;
public class Scanner_hasNext{
  public static void main(String[] args) {
    String st="";
    Scanner sc = new Scanner(System.in);
    do{
      System.out.println("Enter a string: ");
      st = sc.next();
      System.out.println("st="+st);
    }while(sc.hasNext());
    sc.close();
  }
}