import java.util.Scanner;
public class Array_2D_evenSum_oddProduct {
  public static void main(String[] args) {
    int s=0, p=1;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of rows: ");
    int n = sc.nextInt();
    System.out.println("\nEnter number of columns: ");
    int m = sc.nextInt();
    int ar[][] = new int[n][m];

    System.out.println("\nEnter elements: ");
    for(int i=0;i<ar.length;i++){
      for(int j=0;j<ar[i].length;j++){
        ar[i][j] = sc.nextInt();
      }
    }

    System.out.println("\nArray: ");
    for(int i=0;i<ar.length;i++){
      for(int j=0;j<ar[i].length;j++){
        System.out.println("ar["+i+"]["+j+"]="+ar[i][j]);
      }
    }

    for(int i=0;i<ar.length;i++){
      for(int j=0;j<ar[i].length;j++){
        if(ar[i][j]%2==0){
          s = s+ar[i][j];
        }else{
          p = p*ar[i][j];
        }
      }
    }

    System.out.println("\nEven numbers sum is "+s);
    System.out.println("Odd numbers product is "+p);
    sc.close();
  }
}