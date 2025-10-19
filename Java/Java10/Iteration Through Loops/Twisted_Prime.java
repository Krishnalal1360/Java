import java.util.Scanner;
public class Twisted_Prime {
  public static void main(String[] args) {
    int n=0, c=0, d=0, r=0, rev=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    if(n<0 || n==0 || n==1){
      System.out.println("Not Prime!");
      System.out.println("Enter number greater than 1!");
    }else{
      for(int i=2;i<=n/2;i++){
        if(n%i==0){
          c=c+1;
          break;
        }
      }
      if(c==0){
      System.out.println("Number="+n+" is prime!");
      }else{
        System.out.println("Number="+n+" is not prime!");
      }
      d=n;
      while(d>0){
        r=d%10;
        rev=rev*10+r;
        d=d/10;
      }
      c=0;
      for(int i=2;i<=rev/2;i++){
        if(rev%i==0){
          c=c+1;
          break;
        }
      }
      if(c==0){
        System.out.println("Reverse Number="+rev+" is prime!");
        System.out.println("Number="+n+" and Reverse Number="+rev+" are prime!");
        System.out.println("Number="+n+" is Twisted Prime!");
      }else{
        System.out.println("Reverse Number="+rev+" is not prime!");
        System.out.println("Number="+n+" is not Twisted Prime!");
      }
    }
    sc.close();
  }
}