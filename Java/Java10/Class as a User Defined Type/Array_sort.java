import java.util.Scanner;
public class Array_sort {

  private int ar[], n=0;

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

  private void sort(){
    int temp=0;
    for(int i=0;i<ar.length-1;i++){
      temp = ar[i];
      for(int j=i+1;j<ar.length;j++){
        if(ar[j] < ar[i]){
          ar[i] = ar[j];
          ar[j] = temp;
          temp = ar[i];
        }
      }
    }
  }

  private void display(){
    System.out.println("\nSorted array: ");
    for(int i=0;i<n;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
  }

  public static void main(String[] args) {
    Array_sort ob1 = new Array_sort();
    ob1.input();
    ob1.sort();
    ob1.display();
  }
}