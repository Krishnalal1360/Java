import java.util.Scanner;
public class vowelFrequency {

  static private void Frequency(String st){
    int count=0;
    char c1='\u0000', c='\u0000';
    String st1="AEIOU";
    System.out.println("\nString: "+st);
    st = st.toUpperCase();
    System.out.println("String in UpperCase: "+st);
    for(int i=0;i<st1.length();i++){
      c1 = st1.charAt(i);
      for(int j=0;j<st.length();j++){
        c = st.charAt(j);
        if(c1 == c){
          count = count+1;
        }
      }
      System.out.println("Frequency of "+c1+" is "+count);
      count = 0;
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter a string: ");
    String st = sc.next();
    Frequency(st);
    sc.close();
  }
}