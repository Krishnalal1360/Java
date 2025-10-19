import java.util.Scanner;
public class Array_2D_max_min {
  public static void main(String[] args) {
    int max, min;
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
    System.out.println("\nElements are: ");
    for(int i=0;i<ar.length;i++){
      for(int j=0;j<ar[i].length;j++){
        System.out.println("ar["+i+"]["+j+"]="+ar[i][j]);
      }
    }
    
    max=min=ar[0][0];
    for(int i=0;i<ar.length;i++){
      for(int j=1;j<ar[i].length;j++){
        if(ar[i][j] > max){
          max = ar[i][j];
        }
        if(ar[i][j] < min){
          min = ar[i][j];
        }
      }
    }
    System.out.println("\nMaximum element is: "+max);
    System.out.println("\nMinimum element is: "+min);
    sc.close();
  }
}