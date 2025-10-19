import java.util.Scanner;
//import java.lang.String;
public class ASCII_sum_diff {
  public static void main(String[] args) {
    int sum=0, diff=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first character: ");
    char c1 = sc.next().charAt(0);
    System.out.println("Enter second character: ");
    char c2 = sc.next().charAt(0);
    System.out.println("c1="+c1+" and c2="+c2);
    //sum = (int)(c1)+(int)(c2);
    //diff = (int)(c1)-(int)(c2);
    //Type promoting from char to int implicitly
    sum = c1+c2;
    diff = c1-c2;
    System.out.println("Sum of ASCII values of "+c1+" and "+c2+" is: "+sum);
    System.out.println("Difference of ASCII values of "+c1+" and "+c2+" is: "+diff);
    sc.close();
  }
}