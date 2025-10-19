import java.util.Scanner;
public class Array_strings_alphabetical_sort {
  public static void main(String[] args) {
    String temp="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter size for array: ");
    int n = sc.nextInt();
    String st[] = new String[n];
    System.out.println("Enter strings: ");
    for(int i=0;i<st.length;i++){
      st[i] = sc.next();
    }
    System.out.println("Strings are: ");
    for(int i=0;i<st.length;i++){
      System.out.println("st["+i+"]="+st[i]);
    }
    for(int i=0;i<st.length-1;i++){
      temp=st[i];
      for(int j=i+1;j<st.length;j++){
        if((st[j].compareTo(st[i]))<0){
          st[i] = st[j];
          st[j] = temp;
          temp = st[i];
        }
      }
    }
    System.out.println("Strings sorted alphabetically: ");
    for(int i=0;i<st.length;i++){
      System.out.println("st["+i+"]="+st[i]);
    }
    sc.close();
  }
}