import java.util.Scanner;
public class Duck {
  public static void main(String[] args) {
    int n=0, d=0, r=0, c=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    d=n;
    while(d>0){
      r=d%10;
      if(r==0){
        c=c+1;
      }
      d=d/10;
    }
    if(c>0){
      System.out.println("Number="+n+" is a duck!");
    }else{
      System.out.println("Number="+n+" is not a duck!");
    }
    sc.close();
  }
}