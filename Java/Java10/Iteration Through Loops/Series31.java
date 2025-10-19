import java.util.Scanner;
public class Series31 {
  public static void main(String[] args) {
    int n, c=3, s=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n value: ");
    n = sc.nextInt();
    if(n>1){
      System.out.println("Series: ");
      System.out.print(0+" ");
      for(int i=2;i<=n;i++){
        s=s+c;
        System.out.print(s+" ");
        c=c+2;
      }
    }else{
      System.out.println("Enter greater than 1!");
    }
    sc.close();
  }
}