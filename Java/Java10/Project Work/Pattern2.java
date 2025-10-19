import java.util.Scanner;

public class Pattern2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of rows: ");
    int n = sc.nextInt();
    System.out.println();
    for(int i=1;i<=n;i++){
      for(int j=1;j<=i;j++){
        System.out.print(i+" ");
      }
      for(int k=i;k<=n;k++){
        System.out.print((char)(64+i)+" ");
      }
      System.out.println();
    }
    sc.close();
  }
}