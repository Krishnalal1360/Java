import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Short_name_lastIndexOf {
  public static void main(String[] args) {
    int id, l;
    char c;
    String st1="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Full Name: ");
    String st = new String(sc.nextLine());
    System.out.println("Name: \n"+st);
    id = st.lastIndexOf(' ');
    System.out.println("Last index of whitespace: "+id);
    for(int i=0;i<id;i++){
      c = st.charAt(i);
      if(Character.isUpperCase(c)==true){
        st1 = st1.concat(Character.toString(c));
        st1 = st1.concat(". ");
      }
    }
    l = st.length();
    l = l-1;
    for(int i=id+1;i<=l;i++){
      c = st.charAt(i);
      st1 = st1.concat(Character.toString(c));
    }
    System.out.println("Short Name: \n"+st1);
    sc.close();
  }
}