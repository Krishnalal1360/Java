import java.util.Scanner;
public class Automorphic {
  public static void main(String[] args) {
    int n=0, d=0, s=0, r=0, r1=0, rev=0, rev1=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    d=n;
    s=n*n;
    while(d>0){
      r=d%10;
      rev=rev*10+r;
      while(s>0){
        r1=s%10;
        if(r==r1){
          rev1=rev1*10+r1;
          s=s/10;
          break;
        }
      }
      d=d/10;
    }
    if(rev==rev1){
      System.out.println("n="+n+" is automorphic!");
    }else{
      System.out.println("n="+n+" is not automorphic!");
    }
    sc.close();
  }
}