import java.util.Scanner;
public class Array_1D_name_highest_ascii {
  public static void main(String[] args) {
    int a=0, max=0, id=0;
    String st="";
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter size for Name Array: ");
    int n = sc.nextInt();
    String ar[] = new String[n];
    int ar1[] = new int[n];

    System.out.println("\nEnter Names: ");
    sc.nextLine();
    for(int i=0;i<ar.length;i++){
      ar[i] = sc.nextLine();
    }
    System.out.println("\nName Array: ");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }

    for(int i=0;i<ar.length;i++){
      st = ar[i];
      a = 0;
      for(int j=0;j<st.length();j++){
        a = a+(int)(st.charAt(j));
      }
      ar1[i] = a;
    }

    max = ar1[0];
    for(int i=0;i<ar1.length;i++){
      if(ar1[i] > max){
        max = ar1[i];
        id = i;
      }
    }

    System.out.println("\nString "+ar[id]+" has the highest ascii value which is "+max);
    //System.out.println("String "+ar[id]+" has the highest ascii value which is "+ar1[id]);
    sc.close();
  }
}