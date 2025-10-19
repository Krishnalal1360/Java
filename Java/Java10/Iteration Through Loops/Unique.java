import java.util.Scanner;
public class Unique {
  public static void main(String[] args) {
    int n=0, d=0, r=0, d1=0, r1=0, c=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    d=n;
    while(d>0){
      r=d%10;
      d1=n;
      c=0;
      while(d1>0){
        r1=d1%10;
        if(r==r1){
          c=c+1;
        }
        d1=d1/10;
      }
      if(c>1){
        System.out.println("Number="+n+" is not unique!");
        break;
      }
      d=d/10;
    }
    if(c==1){
      System.out.println("Number="+n+" is unique!");
    }
    sc.close();
  }
}
