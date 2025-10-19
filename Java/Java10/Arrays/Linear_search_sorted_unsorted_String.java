import java.util.Scanner;
public class Linear_search_sorted_unsorted_String {
  public static void main(String[] args) {
    int n=0, l=0, f=0;
    String ar1[], e="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the size for String array: ");
    n = sc.nextInt();
    ar1 = new String[n];
    l = ar1.length;
    l = l-1;
    sc.nextLine();
    System.out.println("Enter elements: ");
    for(int i=0;i<=l;i++){
      ar1[i] = sc.nextLine();
    }
    System.out.println("Elements are: ");
    for(int i=0;i<=l;i++){
      System.out.println("ar1["+i+"]="+ar1[i]);
    }
    System.out.println("Enter element to search: ");
    e = sc.nextLine();
    for(int i=0;i<=l;i++){
      if(ar1[i].equals(e)){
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