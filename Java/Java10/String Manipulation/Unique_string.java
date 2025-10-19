import java.util.Scanner;
import java.lang.String;
//import java.lang.Character;
public class Unique_string {
  public static void main(String[] args) {
    int l, f=0;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.next());
    st = st.toUpperCase();
    System.out.println("String: "+st);
    l = st.length();
    l = l-1;
    for(int i=0;i<=l-1;i++){
      for(int j=i+1;j<=l;j++){
        if(st.charAt(i) == st.charAt(j)){
          f = f+1;
        }
      }
    }
    if(f==0){
      System.out.println(st+" is Unique string!");
    }else{
      System.out.println(st+" is not Unique String!");
    }
    sc.close();
  }
}