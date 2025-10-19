import java.util.Scanner;
public class Number1 {
  public static void main(String[] args) {
    int a, b, c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first number: ");
    a=sc.nextInt();
    System.out.println("Enter second number: ");
    b=sc.nextInt();
    System.out.println("Enter third number: ");
    c=sc.nextInt();
    System.out.println("First number: "+a+"\nSecond number: "+b+"\nThird number: "+c);
    if(a==b && b==c && c==a){
      System.out.println("All are equal!");
    }else if(a!=b && b!=c && c!=a){
      System.out.println("All are unequal!");
      if(a>b && a>c){
        System.out.println("a="+a+" is greatest!");
      }else if(b>a && b>c){
        System.out.println("b="+b+" is greatest!");
      }else{
        System.out.println("c="+c+" is greatest!");
      }
    }else if((a==b)||(b==c)||(c==a)){
      System.out.println("Combination of two are equal!");
      if(a>0){
        System.out.println("a="+a+" is positive!");
      }else{
        System.out.println("a="+a+" is negative!");
      }
      if(b>0){
        System.out.println("b="+b+" is positive!");
      }else{
        System.out.println("b="+b+" is negative!");
      }
      if(c>0){
        System.out.println("c="+c+" is positive!");
      }else{
        System.out.println("c="+c+" is negative!");
      }
    }
    sc.close();
  }
}