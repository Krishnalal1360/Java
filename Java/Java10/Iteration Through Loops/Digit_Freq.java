import java.util.Scanner;
public class Digit_Freq {
  public static void main(String[] args) {
    int n=0, d=0, r=0, rev=0, r1=0, d1=0, c;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    d=n;
    while(d>0){
      r=d%10;
      rev=rev*10+r;
      d=d/10;
    }
    d=rev;
    while(d>0){
      r=d%10;
      d1=rev;
      c=0;
      while(d1>0){
        r1=d1%10;
        if(r==r1){
          c=c+1;
        }
        d1=d1/10;
      }
      System.out.println("Digit="+r+" in number="+n+" has frequency="+c);
      d=d/10;
    }
    sc.close();
  }
}