import java.util.Scanner;

public class Array_1D_insert {

  static public void insert(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    int n = sc.nextInt();
    System.out.println("Enter number of insertion operation: ");
    int m = sc.nextInt();
    int ar[] = new int[n+m];
    System.out.println("\nEnter array elements: ");
    for(int i=0;i<n;i++){
      System.out.println("Enter element at index "+i);
      ar[i] = sc.nextInt();
    }
    System.out.println("\nArray 1D: ");
    for(int i=0;i<n;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    int id=0, ele=0;
    for(int a=1;a<=m;a++){
      System.out.println("Enter index to insert: ");
      id = sc.nextInt();
      System.out.println("Enter element to insert: ");
      ele = sc.nextInt();
      for(int i=ar.length-1;i>id;i--){
        ar[i]= ar[i-1];
      }
      ar[id] = ele;
      System.out.println("\nArray 1D: ");
      for(int i=0;i<(n+a);i++){
        System.out.println("ar["+i+"]="+ar[i]);
      }
    }
  }

  public static void main(String[] args) {
    insert();
  }
}