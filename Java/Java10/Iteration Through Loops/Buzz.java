import java.util.Scanner;
public class Buzz {
  public static void main(String[] args) {
    int n=0, r=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    r=n%10;
    if(r==7 || n%7==0){
      System.out.println("n="+n+" is Buzz!");
    }else{
      System.out.println("n="+n+" is not Buzz!");
    }
    sc.close();
  }
}