import java.util.Scanner;
public class Array_Maxmin {

  private int ar[], n=0, min=0, max=0;

  private void input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    n = sc.nextInt();
    ar = new int[n];
    System.out.println("\nEnter elements: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("Enter element at index "+i);
      ar[i] = sc.nextInt();
    }
  }

  private void max(){
    max = ar[0];
    for(int i=1;i<ar.length;i++){
      if(ar[i] > max){
        max = ar[i];
      }
    }
  }

  private void min(){
    min = ar[0];
    for(int i=1;i<ar.length;i++){
      if(ar[i] < min){
        min = ar[i];
      }
    }
  }

  private void display(){
    System.out.println("\nArray: ");
    for(int i=0;i<n;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    System.out.println("\nMaximum element: "+max);
    System.out.println("Minimum element: "+min);
  }

  public static void main(String[] args) {
    Array_Maxmin ob1 = new Array_Maxmin();
    ob1.input();
    ob1.max();
    ob1.min();
    ob1.display();
  }
}