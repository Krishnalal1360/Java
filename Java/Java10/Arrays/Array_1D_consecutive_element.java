import java.util.Scanner;
public class Array_1D_consecutive_element {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    int n = sc.nextInt();
    int ar[] = new int[n];

    System.out.println("\nEnter elements are: ");
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.nextInt();
    }
    
    System.out.println("\nArray is: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }

    System.out.println("\nConsecutive elements are: ");
    for(int i=0;i<ar.length-1;i++){
      if(((ar[i+1]-ar[i]) == 1) || ((ar[i+1]-ar[i]) == -1)){
        System.out.println(ar[i]+" and "+ar[i+1]);
      }
    }
    sc.close();
  }
}