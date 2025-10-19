import java.util.Scanner;
import java.lang.String;
public class Middle_name_insert {
  public static void main(String[] args) {
    int l, id=0;
    char c;
    String st1="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Name: ");
    String st = new String(sc.nextLine());
    System.out.println("Name: \n"+st);
    System.out.println("Enter middle name: ");
    String mn = new String(sc.nextLine());
    System.out.println("Middle name: \n"+mn);
    l = st.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c==' '){
        id = i;
        st1 = st1.concat(Character.toString(c));
        break;
      }else{
        st1 = st1.concat(Character.toString(c));
      }
    }
    st1 = st1.concat(mn);
    for(int i=id;i<=l;i++){
      c = st.charAt(i);
      st1 = st1.concat(Character.toString(c));
    }
    System.out.println("Name with middle name: \n"+st1);
    sc.close();
  }
}