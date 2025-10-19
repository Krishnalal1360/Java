import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class First_char_name {
  public static void main(String[] args) {
    int l, ws=0, id1=0, id2=0;
    char c;
    String st1="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter name: ");
    String st = new String(sc.nextLine());
    l = st.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c == ' '){
        ws = ws+1;
      }
    }
    if(ws==2){
      System.out.println("Name: "+st);
      id1 = st.indexOf(' ');
      id2 = st.lastIndexOf(' ');
      System.out.println("space id1="+id1+", space id2="+id2);
      c = st.charAt(0);
      st1 = st1.concat(Character.toString(c));
      st1 = st1.concat(" ");
      c = st.charAt(id1+1);
      st1 = st1.concat(Character.toString(c));
      st1 = st1.concat(" ");
      c = st.charAt(id2+1);
      st1 = st1.concat(Character.toString(c));
      System.out.println("Short name: "+st1);
    }else{
      System.out.println("Enter first, middle and last name!");
    }
    sc.close();
  }
}