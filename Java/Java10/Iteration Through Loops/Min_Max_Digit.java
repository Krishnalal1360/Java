import java.util.Scanner;
public class Min_Max_Digit {
  public static void main(String[] args) {
    int n, min=0, max=0, d=0, r=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    min=n%10;
    d=n;
    while(d>0){
      r=d%10;
      if(r<min){
        min=r;
      }
      d=d/10;
    }
    d=n;
    while(d>0){
      r=d%10;
      if(r>max){
        max=r;
      }
      d=d/10;
    }
    System.out.println("Number="+n);
    System.out.println("Min digit="+min);
    System.out.println("Max digit="+max);
    sc.close();
  }
}