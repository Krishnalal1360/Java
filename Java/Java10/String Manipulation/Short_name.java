import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
public class Short_name {
  public static void main(String[] args) {
    int l, bs=0, bs1=0;
    char c;
    String st1="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Full Name: ");
    String st = new String(sc.nextLine());
    System.out.println("Name: \n"+st);
    l = st.length();
    for(int i=0;i<l;i++){
      c = st.charAt(i);
      if(Character.isWhitespace(c)==true){
        bs = bs+1;
      }
    }
    System.out.println("bs="+bs);
    bs1=bs;
    for(int i=0;i<l;i++){
      c = st.charAt(i);
      if((Character.isUpperCase(c)==true)&&(bs1>0)){
        st1 = st1.concat(Character.toString(c));
        st1 = st1.concat(". ");
        bs1 = bs1-1;
      }
    }
    for(int i=0;i<l;i++){
      c = st.charAt(i);
      if(bs==bs1){
        st1 = st1.concat(Character.toString(c));
      }
      if(Character.isWhitespace(c)==true){
        bs1=bs1+1;
      }
    }
    System.out.println("Short Name: \n"+st1);
    sc.close();
  }
}