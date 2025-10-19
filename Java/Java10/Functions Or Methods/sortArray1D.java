import java.util.Scanner;
public class sortArray1D {

  static private void bubbleSort(int ar[]){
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

  static private void selectionSort(int ar[]){
    int max=0, temp=0;
    for(int i=0;i<ar.length-1;i++){
      max = i;
      for(int j=i+1;j<ar.length;j++){
        if(ar[j] > ar[max]){
          max = j;
        }
      }
      temp = ar[i];
      ar[i] = ar[max];
      ar[max] = temp;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for Array: ");
    int n = sc.nextInt();
    int ar[] = new int[n];
    System.out.println("\nEnter elements: ");
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.nextInt();
    }
    System.out.println("\nArray before sort: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    bubbleSort(ar);
    System.out.println("\nArray sorted in ascending order: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    selectionSort(ar);
    System.out.println("\nArray sorted in descending order: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
    sc.close();
  }
}