import java.util.Scanner;
public class Array_1D_linear_search_string {
  public static void main(String[] args) {
    int f=0;
    String e="";
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for array: ");
    int n = sc.nextInt();
    String ar[] = new String[n];

    System.out.println("\nEnter names: ");
    sc.nextLine();
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.nextLine();
    }

    System.out.println("\nArray is: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }

    System.out.println("\nEnter a name to search: ");
    e = sc.nextLine();
    
    for(int i=0;i<ar.length;i++){
      if(ar[i].equals(e)){
        System.out.println("\nName "+e+" is found at index "+i);
        f = 1;
        break;
      }
    }

    if(f == 0){
      System.out.println("\nName "+e+" is not found!");
    }
    sc.close();
  }
}