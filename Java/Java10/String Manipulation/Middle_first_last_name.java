import java.util.Scanner;
import java.lang.String;
//import java.lang.Character;
public class Middle_first_last_name {
  public static void main(String[] args) {
    int l, ws=0, id1=0, id2=0;
    char c;
    String st1="", st2="";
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
      l = st.length();
      l = l-1;
      st1 = st.substring(id2+1,l+1);
      st2 = st2.concat(st1);
      st2 = st2.concat(" ");
      st1 = st.substring(0,id1+1);
      st2 = st2.concat(st1);
      st1 = st.substring(id1+1,id2);
      st2 = st2.concat(st1);
      System.out.println("Last First Middle name: \n"+st2);
    }else{
      System.out.println("Enter first, middle and last name!");
    }
    sc.close();
  }
}