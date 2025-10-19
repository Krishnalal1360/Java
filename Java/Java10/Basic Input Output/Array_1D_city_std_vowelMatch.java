import java.util.Scanner;
public class Array_1D_city_std_vowelMatch {
  public static void main(String[] args) {
    int f=0, g=0;
    char c='\u0000', c1='\u0000';
    String st="", st1="aeiouAEIOU";

    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter equal size for both City and STD array");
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

      System.out.println("\nEnter STD Codes: ");
      for(int i=0;i<ar1.length;i++){
        ar1[i] = sc.nextInt();
      }
      System.out.println("\nSTD Array: ");
      for(int i=0;i<ar1.length;i++){
        System.out.println("ar1["+i+"]="+ar1[i]);
      }

      for(int i=0;i<ar.length;i++){
        st = ar[i];
        c = st.charAt(0);
        f = 0;
        for(int j=0;j<st1.length();j++){
          c1 = st1.charAt(j);
          if(c == c1){
            f = 1;
            g = 1;
            break;
          }
        }
        if(f == 1){
          System.out.println("\nCity "+st+" begins with a vowel");
          System.out.println("STD code of "+st+" is "+ar1[i]);
        }
      }
      if(g == 0){
        System.out.println("\nNo City string begins with a vowel");
      }
    }
    sc.close();
  }
}