import java.util.Scanner;
public class Array_string_sorted {
  public static void main(String[] args) {
    char c[], temp='\u0000';
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.next());
    st = st.toUpperCase();
    System.out.println("String in UpperCase: "+st);
    /*l = st.length();
    c = new char[l];
    for(int i=0;i<l;i++){
      c[i] = st.charAt(i);
    }
    System.out.println("Elements are: ");
    for(int i=0;i<l;i++){
      System.out.println("c["+i+"]="+c[i]);
    }*/
    c = st.toCharArray();
    System.out.println("Characters are: ");
    for(int i=0;i<c.length;i++){
      System.out.println("c["+i+"]="+c[i]);
    }
    for(int i=0;i<c.length-1;i++){
      temp = c[i];
      for(int j=i+1;j<c.length;j++){
        if(c[j] < c[i]){
          c[i] = c[j];
          c[j] = temp;
          temp = c[i];
        }
      }
    }
    System.out.println("Sorted characters in ascending order: ");
    for(int i=0;i<c.length;i++){
      System.out.println("c["+i+"]="+c[i]);
    }
    sc.close();
  }
}
