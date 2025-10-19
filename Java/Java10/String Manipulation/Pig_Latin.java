import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Pig_Latin {
  public static void main(String[] args) {
    int l, l1, id=-1;
    char c, c1;
    String st1 = "aeiouAEIOU", st2="", st3="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string: ");
    String st = new String(sc.nextLine());
    System.out.println("String: "+st);
    st = st.toLowerCase();
    System.out.println("LowerCase String: "+st);
    l = st.length();
    l = l-1;
    l1 = st1.length();
    l1 = l1-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      for(int j=0;j<=l1;j++){
        c1 = st1.charAt(j);
        if(c==c1){
          id = i;
          break;
        }
      }
      if(id!=i){
        st2 = st2.concat(Character.toString(c));
      }else{
        break;
      }
    }
    for(int i=id;i<=l;i++){
      c = st.charAt(i);
      st3 = st3.concat(Character.toString(c));
    }
    st3 = st3.concat(st2);
    st3 = st3.concat("ay");
    System.out.println("Pig Latin: "+st3);
    sc.close();
  }
}