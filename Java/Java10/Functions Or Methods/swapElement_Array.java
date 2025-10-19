import java.util.Scanner;
public class swapElement_Array {

  static private void Swap(int ar[]){
    int temp=0;
    for(int i=0;i<ar.length-1;i=i+2){
      temp = ar[i];
      ar[i] = ar[i+1];
      ar[i+1] = temp;
    }
    System.out.println("\nArray after swapping: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    int n = sc.nextInt();
    int ar[] = new int[n];
    System.out.println("\nEnter elements: ");
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.nextInt();
    }
    System.out.println("\nArray: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    Swap(ar);
    sc.close();
  }
}