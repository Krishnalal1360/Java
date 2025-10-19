import java.util.Scanner;
public class Linear_search_sorted_unsorted_char {
  public static void main(String[] args) {
    int n=0, l=0, f=0;
    char ar1[], e='\u0000';
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the size for char array: ");
    n = sc.nextInt();
    ar1 = new char[n];
    l = ar1.length;
    l = l-1;
    System.out.println("Enter elements: ");
    for(int i=0;i<=l;i++){
      ar1[i] = sc.next().charAt(0);
    }
    System.out.println("Elements are: ");
    for(int i=0;i<=l;i++){
      System.out.println("ar1["+i+"]="+ar1[i]);
    }
    System.out.println("Enter element to search: ");
    e = sc.next().charAt(0);
    for(int i=0;i<=l;i++){
      if(ar1[i] == e){
        System.out.println("Element "+e+" is found at index "+i);
        f = 1;
        break;
      }
    }
    if(f==0)
      System.out.println("Element "+e+" is not found in the array");
    sc.close();
  }
}