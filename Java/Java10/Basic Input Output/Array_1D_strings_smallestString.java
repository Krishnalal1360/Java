import java.util.Scanner;
import java.lang.String;
public class Array_1D_strings_smallestString {
  public static void main(String[] args) {
    String min="";

    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    int n = sc.nextInt();
    String ar[] = new String[n];

    System.out.println("\nEnter string: ");
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.next();
    }

    System.out.println("\nStrings: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }

    min = ar[0];
    for(int i=1;i<ar.length;i++){
      if((ar[i].compareTo(min)) < 0){
        min = ar[i];
      }
    }

    System.out.println("\nSmallest String based on alphabetical order: \n"+min);
    sc.close();
  }
}