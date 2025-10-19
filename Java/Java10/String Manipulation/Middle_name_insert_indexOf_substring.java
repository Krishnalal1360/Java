import java.util.Scanner;
import java.lang.String;
public class Middle_name_insert_indexOf_substring {
  public static void main(String[] args) {
    int l, id=0;
    String st1="", st2="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Name: ");
    String st = new String(sc.nextLine());
    System.out.println("Name: \n"+st);
    System.out.println("Enter middle name: ");
    String mn = new String(sc.nextLine());
    System.out.println("Middle name: \n"+mn);
    //id = st.indexOf(' ');
    id = st.lastIndexOf(' ');
    System.out.println("id="+id);
    st1 = st.substring(0,id+1);
    st1 = st1.concat(mn);
    l = st.length();
    l = l-1;
    st2 = st.substring(id,l+1);
    st1 = st1.concat(st2);
    System.out.println("New Name: \n"+st1);
    sc.close();
  }
}