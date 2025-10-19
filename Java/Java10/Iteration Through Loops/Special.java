import java.util.Scanner;
public class Special {
  public static void main(String[] args) {
    int n=0, d=0, r=0, f=1, s=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    d=n;
    while(d>0){
      r=d%10;
      f=1;
      for(int i=1;i<=r;i++){
        f=f*i;
      }
      s=s+f;
      d=d/10;
    }
    if(s==n){
      System.out.println("n="+n+" is Special!");
    }
    else{
      System.out.println("n="+n+" is not Special!");
    }
    sc.close();
  }
}
