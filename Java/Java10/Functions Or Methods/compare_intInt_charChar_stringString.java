import java.util.Scanner;
public class compare_intInt_charChar_stringString {

  static private void Compare(int a, int b){
    System.out.println("\nFirst number: "+a);
    System.out.println("Second number: "+b);
    if(a > b){
      System.out.println(a+" is greater than "+b);
    }else if(b > a){
      System.out.println(b+" is greater than "+a);
    }else{
      System.out.println(a+" is equal to "+b);
    }
  }

  static private void Compare(char c1, char c2){
    System.out.println("\nFirst character: "+c1);
    System.out.println("Second character: "+c2);
    if((int)(c1) > (int)(c2)){
      System.out.println(c1+" is greater than "+c2);
      System.out.println("ASCII of "+c1+" is "+(int)(c1));
      System.out.println("ASCII of "+c2+" is "+(int)(c2));
    }else if((int)(c2) > (int)(c1)){
      System.out.println(c2+" is greater than "+c1);
      System.out.println("ASCII of "+c1+" is "+(int)(c1));
      System.out.println("ASCII of "+c2+" is "+(int)(c2));
    }else{
      System.out.println(c1+" is equal to "+c2);
      System.out.println("ASCII of "+c1+" is "+(int)(c1));
      System.out.println("ASCII of "+c2+" is "+(int)(c2));
    }
  }

  static private void Compare(String st1, String st2){
    System.out.println("\nFirst string: "+st1);
    System.out.println("Second string: "+st2);
    if(st1.length() > st2.length()){
      System.out.println(st1+" is greater than "+st2);
      System.out.println("Length of "+st1+" is "+st1.length());
      System.out.println("Length of "+st2+" is "+st2.length());
    }else if(st2.length() > st1.length()){
      System.out.println(st2+" is greater than "+st1);
      System.out.println("Length of "+st1+" is "+st1.length());
      System.out.println("Length of "+st2+" is "+st2.length());
    }else{
      System.out.println(st1+" is equal to "+st2);
      System.out.println("Length of "+st1+" is "+st1.length());
      System.out.println("Length of "+st2+" is "+st2.length());
    }
  }

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.println("\nComparing 2 integers");
    System.out.println("Enter first integer: ");
    int a = sc.nextInt();
    System.out.println("Enter second integer: ");
    int b = sc.nextInt();
    Compare(a, b);

    System.out.println("\nComparing 2 characters");
    System.out.println("Enter first character: ");
    char c1 = sc.next().charAt(0);
    System.out.println("Enter second character: ");
    char c2 = sc.next().charAt(0);
    Compare(c1, c2);

    System.out.println("\nComparing 2 strings");
    System.out.println("Enter first string: ");
    String st1 = sc.next();
    System.out.println("Enter second string: ");
    String st2 = sc.next();
    Compare(st1, st2);
    sc.close();
  }
}