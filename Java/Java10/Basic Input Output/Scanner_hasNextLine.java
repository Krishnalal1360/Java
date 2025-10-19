import java.util.Scanner;
public class Scanner_hasNextLine{
  public static void main(String[] args) {
    String st="";
    Scanner sc = new Scanner(System.in);
    do{
      System.out.println("Enter strings: ");
      st = sc.nextLine();
      System.out.println("st="+st);
    }while(sc.hasNextLine());
    sc.close();
  }
}