import java.util.Scanner;
public class ISBN {
  public static void main(String[] args) {
    int n, d, c=0, r=0, s=0, i=10;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter ISBN number: ");
    n = sc.nextInt();
    d=n;
    while(d>0){
      c=c+1;
      d=d/10;
    }
    if(c==10){
      d=n;
      while(d>0){
        r=d%10;
        s=s+(i*r);
        i=i-1;
        d=d/10;
      }
      if(s%11==0){
        System.out.println("ISBN number="+n+" is valid!");
      }else{
        System.out.println("ISBN number="+n+" is not valid!");
      }
    }else{
      System.out.println("Enter 10-digit ISBN number!");
    }
    sc.close();
  }
}