import java.util.Scanner;

public class Pattern3 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of rows: ");
    int n = sc.nextInt();
    System.out.println();
    for(int i=1;i<=n;i++){
      for(int j=1;j<=(n-i);j++){
        System.out.print(" ");
      }
      for(int k=1;k<=i;k++){
        System.out.print(k);
      }
      for(int l=(i-1);l>=1;l--){
        System.out.print(l);
      }
      System.out.println();
    }
    for(int i=(n-1);i>=1;i--){
      for(int j=(n-1);j>=i;j--){
        System.out.print(" ");
      }
      for(int k=1;k<=i;k++){
        System.out.print(k);
      }
      for(int l=(i-1);l>=1;l--){
        System.out.print(l);
      }
      System.out.println();
    }
    sc.close();
  }
}