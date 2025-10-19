import java.util.Scanner;

public class Pattern4 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of rows: ");
    int n = sc.nextInt();
    System.out.println();
    for(int i=n;i>=1;i--){
      for(int j=1;j<=i;j++){
        System.out.print(j);
      }
      for(int m=(n-i);m>=1;m--){
        System.out.print(" ");
      }
      for(int k=1;k<=(n-i);k++){
        System.out.print(" ");
      }
      for(int l=i;l>=1;l--){
        System.out.print(l);
      }
      System.out.println();
    }
    sc.close();
  }
}