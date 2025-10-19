import java.util.Scanner;
import java.lang.String;
//import java.lang.Character;
public class Middle_name_delete {
  public static void main(String[] args) {
    int l, ws=0, id=0;
    char c;
    String st1 = "";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter first, middle and last name: ");
    String st = new String(sc.nextLine());
    System.out.println("Name: "+st);
    l = st.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c == ' '){
        ws = ws+1;
      }
    }
    if(ws == 2){
      id = st.indexOf(' ');
      st1 = st.substring(0, id);
      id = st.lastIndexOf(' ');
      st1 = st1.concat(st.substring(id, st.length()));
      System.out.println("Name after deleting middle name: "+st1);
    }else{
      System.out.println("Enter first, middle and last name!");
    }
    sc.close();
  }
}