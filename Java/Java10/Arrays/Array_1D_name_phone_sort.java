import java.util.Scanner;
public class Array_1D_name_phone_sort {
  public static void main(String[] args) {
    long pn=0l, f=0, temp2=0l;
    String temp1="";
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

        //sorting names in alphabetical order
        for(int i=0;i<ar1.length-1;i++){
          temp1 = ar1[i];
          temp2 = ar2[i];
          for(int j=i+1;j<ar1.length;j++){
            if((ar1[j].compareTo(ar1[i])) < 0){
              ar1[i] = ar1[j];
              ar1[j] = temp1;
              temp1 = ar1[i];
  
              ar2[i] = ar2[j];
              ar2[j] = temp2;
              temp2 = ar2[i];
            }
          }
        }

        System.out.println("\nSorted Name with Phone are: ");
        for(int i=0;i<ar1.length;i++){
          System.out.println("Name: "+ar1[i]+" and Phone: "+ar2[i]);
        }
      }
    }
    sc.close();
  }
}