import java.util.Scanner;
public class Array_1D_name_phone_search {
  public static void main(String[] args) {
    long pn=0l, f=0, g=0;
    String st="";
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter equal size for both array: ");
    System.out.println("Enter size for Name array: ");
    int n = sc.nextInt();
    System.out.println("Enter size for Phone array: ");
    int m = sc.nextInt();

    if(n != m){
      System.out.println("\nEnter equal size!");
    }else{
      String ar1[] = new String[n];
      long ar2[] = new long[m];

      System.out.println("\nEnter names: ");
      sc.nextLine();
      for(int i=0;i<ar1.length;i++){
        ar1[i] = sc.nextLine();
      }
      System.out.println("\nName Array: ");
      for(int i=0;i<ar1.length;i++){
        System.out.println("ar1["+i+"]="+ar1[i]);
      }

      System.out.println("\nEnter phone numbers: ");
      for(int i=0;i<ar2.length;i++){
        pn = sc.nextLong();
        if((pn >= 1_000_000_000l) && (pn <= 9_999_999_999l)){
          ar2[i] = pn;
        }else{
          f = 1;
          break;
        }
      }
      if(f == 1){
        System.out.println("Enter 10-digit phone number!");
      }else{
        System.out.println("\nPhone Array: ");
        for(int i=0;i<ar2.length;i++){
          System.out.println("ar2["+i+"]="+ar2[i]);
        }

        //searching name
        System.out.println("\nEnter name to search: ");
        sc.nextLine();
        st = sc.nextLine();
        for(int i=0;i<ar1.length;i++){
          if(ar1[i].equalsIgnoreCase(st)){
            System.out.println("Name "+st+" is searched successfully at index "+i);
            g = 1;
            break;
          }
        }
        
        if(g == 0){
          System.out.println("\n Name "+st+" is not present in the Name Array!");
        }
      }
    }
    sc.close();
  }
}