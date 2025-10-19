import java.util.Scanner;
public class Array_1D_city_std_search {
  public static void main(String[] args) {
    int std=0, f=0, f1=0;
    String st="";
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter equal size for both City and STD Array");
    System.out.println("Enter size for City Array: ");
    int n = sc.nextInt();
    System.out.println("Enter size for STD Array: ");
    int m = sc.nextInt();

    if(n != m){
      System.out.println("\nEnter equal size!");
    }else{
      String ar[] = new String[n];
      int ar1[] = new int[m];

      System.out.println("\nEnter City Names: ");
      for(int i=0;i<ar.length;i++){
        ar[i] = sc.next();
      }
      System.out.println("\nCity Array: ");
      for(int i=0;i<ar.length;i++){
        System.out.println("ar["+i+"]="+ar[i]);
      }

      System.out.println("\nEnter number of digits for STD Code: ");
      int d = sc.nextInt();
      System.out.println("\nEnter STD Codes: ");
      for(int i=0;i<ar1.length;i++){
        std = sc.nextInt();
        st = Integer.toString(std);
        if(st.length() == d){
          ar1[i] = std;
        }else{
          f = 1;
          break;
        }
      }

      if(f == 1){
        System.out.println("\nEnter "+d+" digit STD Code!");
      }else{
        System.out.println("\nSTD Array: ");
        for(int i=0;i<ar1.length;i++){
          System.out.println("ar1["+i+"]="+ar1[i]);
        }

        System.out.println("\nEnter City name to search: ");
        st = sc.next();

        for(int i=0;i<ar.length;i++){
          if(ar[i].equals(st)){
            System.out.println("\nCity "+ar[i]+" is found at index "+i+" and it's STD is "+ar1[i]);
            f1 = 1;
          }
        }

        if(f1 == 0){
          System.out.println("\nCity "+st+" is not found!");
        }
      }
    }
    sc.close();
  }
}