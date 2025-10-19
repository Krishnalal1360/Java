import java.util.Scanner;
public class Array_2D_rightDiagonal1_other0 {
  public static void main(String[] args) {
    int num=0, f=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter equal number of rows and columns");
    System.out.println("Enter number of rows: ");
    int n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    int m = sc.nextInt();

    if(n != m){
      System.out.println("\nEnter equal size for Square Matrix!");
    }else{
      int ar[][] = new int[n][m];
      
      System.out.println("\nEnter numbers: ");
      System.out.println("Enter 1 for Right Diagonal");
      System.out.println("Enter 0 for Other");
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          if((i+j) == (n-1)){
            System.out.println("Enter for Right Diagonal: ");
            num = sc.nextInt();
            if(num == 1){
              ar[i][j] = num;
            }else{
              f = 1;
              break;
            }
          }else{
            System.out.println("Enter for Other: ");
            num = sc.nextInt();
            if(num == 0){
              ar[i][j] = num;
            }else{
              f = 1;
              break;
            }
          }
        }
        if(f == 1){
          break;
        }
      }

      if(f == 1){
        System.out.println("\nEnter 1 for Right Diagonal and 0 for Other!");
      }else{
        System.out.println("\nMarix: ");
        for(int i=0;i<ar.length;i++){
          for(int j=0;j<ar[i].length;j++){
            System.out.print(ar[i][j]+" ");
          }
          System.out.println();
        }
      }
    }
    sc.close();
  }
}