import java.util.Scanner;
public class Array_1D_merging_two_array {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for Array 1: ");
    int n = sc.nextInt();
    System.out.println("Enter size for Array 2: ");
    int m = sc.nextInt();
    int ar[] = new int[n];
    int ar1[] = new int[m];
    int ar2[] = new int[n+m];

    System.out.println("\nEnter elements for Array 1: ");
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.nextInt();
    }
    System.out.println("\nArray 1: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }

    System.out.println("\nEnter elements for Array 2: ");
    for(int i=0;i<ar1.length;i++){
      ar1[i] = sc.nextInt();
    }
    System.out.println("\nArray 2: ");
    for(int i=0;i<ar1.length;i++){
      System.out.println("ar1["+i+"]="+ar1[i]);
    }

    System.out.println("\nArray 3 after merging Array 1 and 2: ");
    /*for(int i=0;i<ar.length;i++){
      ar2[i] = ar[i];
    }
    for(int i=0;i<ar1.length;i++){
      ar2[i+(ar.length)] = ar1[i];
    }*/

    for(int i=0;i<ar2.length;i++){
      if(i < ar.length){
        ar2[i] = ar[i];
      }else{
        ar2[i] = ar1[i-(ar1.length-1)];
      }
    }

    for(int i=0;i<ar2.length;i++){
      System.out.println("ar2["+i+"]="+ar2[i]);
    }
    sc.close();
  }
}