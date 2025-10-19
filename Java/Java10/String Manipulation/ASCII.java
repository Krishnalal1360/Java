import java.util.Scanner;
public class ASCII {
  public static void main(String[] args) {
    char c, d;
    int a, b;
    Scanner sc = new Scanner(System.in);
    System.out.println("Character to ASCII");
    System.out.println("Enter a character: ");
    c = sc.next().charAt(0);
    System.out.println("Character is: "+c);
    a = (int)(c);
    System.out.println("ASCII value: "+a);
    System.out.println("ASCII to Character");
    System.out.println("Enter ASCII value: ");
    b = sc.nextInt();
    System.out.println("ASCII value: "+b);
    d = (char)(b);
    System.out.println("Character is: "+d);
    sc.close();
  }
}
