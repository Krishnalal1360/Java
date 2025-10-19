import java.util.Scanner;
public class calculate_intChar_int2Char {

  static private void Calculate(int n, char c){
    if(n < 0){
      System.out.println("\nEnter positive number!");
    }else{
      System.out.println("\nNumber: "+n);
      System.out.println("Character: "+c);
      if(c == 's'){
        if(n%7 == 0){
          System.out.println("\nNumber "+n+" is divisible by 7");
        }else{
          System.out.println("\nNumber "+n+" is not divisible by 7");
        }
      }else{
        if(n%10 == 7){
          System.out.println("\nLast digit is 7 of number "+n);
        }else{
          System.out.println("\nLast digit is not 7 of number "+n);
        }
      }
    }
  }

  static private void Calculate(int a, int b, char c){
    if((a<0) || (b<0)){
      System.out.println("\nEnter positive numbers!");
    }else{
      System.out.println("\nFirst number: "+a);
      System.out.println("Second number: "+b);
      if(c == 'g'){
        if(a > b){
          System.out.println("\n"+a+" is greater than "+b);
        }else{
          System.out.println("\n"+b+" is greater than "+a);
        }
      }else{
        if(a < b){
          System.out.println("\n"+a+" is smaller than "+b);
        }else{
          System.out.println("\n"+b+" is smaller than "+a);
        }
      }
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("\nEnter a positive number: ");
    int n = sc.nextInt();
    System.out.println("Enter s to check divisibility by 7");
    System.out.println("Enter any character except s to check last digit contains 7");
    char c = sc.next().charAt(0);
    Calculate(n, c);

    System.out.println("\nEnter first positive number: ");
    int a = sc.nextInt();
    System.out.println("Enter second positive number: ");
    int b = sc.nextInt();
    System.out.println("Enter g to calculate greater number");
    System.out.println("Enter any character except g to calculate smaller number");
    c = sc.next().charAt(0);
    Calculate(a, b, c);
    sc.close();
  }
}