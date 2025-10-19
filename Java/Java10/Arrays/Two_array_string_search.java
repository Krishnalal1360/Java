import java.util.Scanner;
public class Two_array_string_search {
  public static void main(String[] args) {
    int f=0;
    String st="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter equal size for two array: ");
    int n = sc.nextInt();
    String ar1[] = new String[n];
    String ar2[] = new String[n];

    sc.nextLine();
    System.out.println("Enter elements for array 1: ");
    for(int i=0;i<ar1.length;i++){
      ar1[i] = sc.nextLine();
    }
    System.out.println("Array 1 elements are: ");
    for(int i=0;i<ar1.length;i++){
      System.out.println("ar1["+i+"]="+ar1[i]);
    }

    System.out.println("\nEnter elements for array 2: ");
    for(int i=0;i<ar2.length;i++){
      ar2[i] = sc.nextLine();
    }
    System.out.println("Array 1 elements are: ");
    for(int i=0;i<ar2.length;i++){
      System.out.println("ar2["+i+"]="+ar2[i]);
    }

    System.out.println("\nEnter state to search it's capital: ");
    st = sc.nextLine();

    for(int i=0;i<ar1.length;i++){
      if(st.equals(ar1[i])){
        System.out.println("State: "+ar1[i]);
        System.out.println("Capital: "+ar2[i]);
        f = 1;
        break;
      }
    }
    if(f == 0){
      System.out.println("Wrong state input!");
    }
    sc.close();
  }
}