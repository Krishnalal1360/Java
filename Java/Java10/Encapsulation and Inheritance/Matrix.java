import java.util.Scanner;

class mat{

  private int n, m, ar[][], sum=0;
  //private int ra[][];

  public void getdata(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter equal number of rows and columns");
    System.out.println("Enter number of rows: ");
    n = sc.nextInt();
    System.out.println("Enter number of columns: ");
    m = sc.nextInt();
    if(n!=m){
      System.out.println("Enter equal number of rows and columns");
      System.exit(0);
    }else{
      ar = new int[n][m];
      System.out.println("\nEnter elements: ");
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          System.out.println("Enter element at index ar["+i+"]["+j+"]: ");
          ar[i][j] = sc.nextInt();
        }
      }
      System.out.println("\nArray 2D: ");
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          System.out.println("ar["+i+"]["+j+"]="+ar[i][j]);
        }
      }
      System.out.println("\nMatrix: ");
      for(int i=0;i<ar.length;i++){
        for(int j=0;j<ar[i].length;j++){
          System.out.print(ar[i][j]+" ");
        }
        System.out.println();
      }
    }
  }

  public void rowsum(){
    for(int i=0;i<ar.length;i++){
      sum = 0;
      for(int j=0;j<ar[i].length;j++){
        sum = sum+ar[i][j];
      }
      System.out.println("Row "+(i+1)+" sum: "+sum);
    }
  }

  public void colsum(){
    //Only possible for square matrix
    /*ra = new int[m][n];
    for(int i=0;i<ar.length;i++){
      for(int j=0;j<ar[i].length;j++){
        ra[i][j] = ar[j][i];
      }
    }
    for(int i=0;i<ra.length;i++){
      sum = 0;
      for(int j=0;j<ra[i].length;j++){
        sum = sum+ra[i][j];
      }
      System.out.println("Column "+(i+1)+" sum: "+sum);
    }*/
    //Only possible for square matrix
    for(int i=0;i<ar.length;i++){
      sum = 0;
      for(int j=0;j<ar[i].length;j++){
        sum = sum+ar[j][i];
      }
      System.out.println("Column "+(i+1)+" sum: "+sum);
    }
  }

}


public class Matrix extends mat {
  public static void main(String[] args) {
    Matrix ob1 = new Matrix();
    ob1.getdata();
    ob1.rowsum();
    ob1.colsum();
  }
}