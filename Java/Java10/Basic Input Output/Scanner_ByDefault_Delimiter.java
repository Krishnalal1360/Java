import java.util.Scanner;
public class Scanner_ByDefault_Delimiter{
  public static void main(String[] args) {
    int a=0;
    char c='\u0000';
    String n="";
    float w=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter Name: ");
    n = sc.nextLine();
    System.out.println("\nEnter Gender: ");
    c = sc.next().charAt(0);
    System.out.println("\nEnter Age: ");
    a = sc.nextInt();
    System.out.println("\nEnter Weight: ");
    w = sc.nextFloat();
    System.out.println("\nName: "+n+"\nGender: "+c+"\nAge: "+a+"\nWeight: "+w);
    sc.close();
  }
}