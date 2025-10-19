import java.util.Scanner;
public class Scanner_UseDelimiter {
  public static void main(String[] args) {
    String st1="", st2="", st3="";
    Scanner sc = new Scanner(System.in);
    sc.useDelimiter(",");
    System.out.println("Enter three names separated by comma: ");
    System.out.println("\nEnter first name: ");
    st1 = sc.next();
    System.out.println("\nEnter second name: ");
    st2 = sc.next();
    System.out.println("\nEnter third name: ");
    st3 = sc.next();
    System.out.println("\nFirst Name: \n"+st1+"\nSecond Name: "+st2+"\nThird Name: "+st3);
    sc.close();
  }
}