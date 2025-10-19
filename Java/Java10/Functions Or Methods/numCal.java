import java.util.Scanner;
public class numCal {

  static private void num_cal(int num, char ch){
    System.out.println("\nNumber: "+num);
    if(ch == 's'){
      System.out.println("Square of "+num+" is "+(num*num));
    }else{
      System.out.println("Cube of "+num+" is "+(num*num*num));
    }
  }

  static private void num_cal(int a, int b, char ch){
    System.out.println("\na: "+a);
    System.out.println("b: "+b);
    if(ch == 'p'){
      System.out.println("Product of "+a+" and "+b+" is "+(a*b));
    }else{
      System.out.println("Sum of "+a+" and "+b+" is "+(a+b));
    }
  }

  static private void num_cal(String st1, String st2){
    System.out.println("\nString 1: "+st1);
    System.out.println("String 2: "+st2);
    if(st1.equals(st2)){
      System.out.println("String "+st1+" and "+st2+" are equal!");
    }else{
      System.out.println("String "+st1+" and "+st2+" are not equal!");
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a number: ");
    int num = sc.nextInt();
    System.out.println("Enter character s to compute square or any other to compute cube: ");
    char ch = sc.next().charAt(0);
    num_cal(num, ch);
    System.out.println("\nEnter value for a: ");
    int a = sc.nextInt();
    System.out.println("Enter value for b: ");
    int b = sc.nextInt();
    System.out.println("Enter character p to compute product or any other to compute add: ");
    ch = sc.next().charAt(0);
    num_cal(a, b, ch);
    System.out.println("\nEnter a string: ");
    String st1 = sc.next();
    System.out.println("Enter a string: ");
    String st2 = sc.next();
    num_cal(st1, st2);
    sc.close();
  }
}