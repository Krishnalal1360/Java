import java.util.Scanner;
public class manip_stringInt_intChar {

  static private void Manip(String st, int n){
    System.out.println("\nString: "+st);
    System.out.println("Number: "+n);
    if(n%2 == 0){
      System.out.println("\nEven Index Character/s: ");
      for(int i=0;i<st.length();i=i+2){
        System.out.println(st.charAt(i));
      }
    }else{
      System.out.println("\nOdd Index Character/s: ");
      for(int i=1;i<st.length();i=i+2){
        System.out.println(st.charAt(i));
      }
    }
  }

  static private void Manip(int n, char c){
    System.out.println("\nNumber: "+n);
    System.out.println("Character: "+c);
    if(c == 's'){
      System.out.println("\nSquare of "+n+" is "+(n*n));
    }else{
      System.out.println("\nCube of "+n+" is "+(n*n*n));
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a string: ");
    String st = sc.next();
    System.out.println("Enter a positive number: ");
    int n = sc.nextInt();
    if(n >= 0){
      Manip(st, n);
    }else{
      System.out.println("\nInvalid input!");
    }
    System.out.println("\nEnter a number: ");
    n = sc.nextInt();
    System.out.println("Enter s to calculate square of number");
    System.out.println("Enter any character except s to calculate cube of number");
    System.out.println("Enter a character: ");
    char c = sc.next().charAt(0);
    Manip(n, c);
    sc.close();
  }
}