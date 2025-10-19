import java.util.Scanner;
public class Array_2D_store_department_monthlySalary {
  public static void main(String[] args) {
    int f=0;
    float s=0.0f;
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter number of Store: ");
    int n = sc.nextInt();
    System.out.println("Enter number of Department for each Store: ");
    int m = sc.nextInt();
    float ar[][] = new float[n][m];

    System.out.println("\nEnter Monthly Salary");
    for(int i=0;i<ar.length;i++){
      System.out.println("Store Number "+i);
      for(int j=0;j<ar[i].length;j++){
        System.out.println("Department Number "+i+j);
        ar[i][j] = sc.nextFloat();
      }
      System.out.println();
    }

    System.out.println("\nMonthly Salary: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("Store Number "+i);
      for(int j=0;j<ar[i].length;j++){
        System.out.println("Department Number "+i+j);
        System.out.println("Salary: "+ar[i][j]);
      }
      System.out.println();
    }

    System.out.println("\nEnter Monthly Salary to search: ");
    s = sc.nextFloat();
    for(int i=0;i<ar.length;i++){
      for(int j=0;j<ar[i].length;j++){
        if(ar[i][j] == s){
          System.out.println("\nMonthly Salary "+s+" is searched successfully!");
          System.out.println("Store number "+i+", Department number "+i+j);
          f = 1;
          break;
        }
      }
    }

    if(f == 0){
      System.out.println("\nMonthly Salary "+s+" is not found!");
    }
    sc.close();
  }
}