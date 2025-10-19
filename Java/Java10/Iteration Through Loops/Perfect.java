import java.util.Scanner;
public class Perfect {
  public static void main(String[] args) {
    int n, s=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    n = sc.nextInt();
    for(int i=1;i<n;i++){
      if(n%i==0){
        s=s+i;
      }
    }
    if(s==n){
      System.out.println("n="+n+" is perfect number");
    }else{
      System.out.println("n="+n+" is not perfect number");
    }
    sc.close();
  }
}
