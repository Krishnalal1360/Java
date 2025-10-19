import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
import java.io.File;
public class Filepath_name_extension {
  public static void main(String[] args) {
    int l, bs=0, bs1=0, d=0;
    char c;
    String st1="", st2="", st3="", st4="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the filepath: ");
    //E:\BlueJ\String Manipulation\Filepath_name_extension.java
    String st = new String(sc.nextLine());
    System.out.println("Filepath: \n"+st);
    System.out.println("Length: "+st.length());
    l = st.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(c==File.separatorChar){
        bs = bs+1;
      }
    }
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if((c==File.separatorChar)||(c!=File.separatorChar)){
        if(c==File.separatorChar){
          bs1 = bs1+1;
          st1 = st1.concat(Character.toString(c));
        }else{
          st1 = st1.concat(Character.toString(c));
        }
      }
      if(bs1==bs){
        break;
      }
    }
    bs1=0;
    for(int i=0;i<=l;i++){
      c = st.charAt(i);
      if(bs1==bs){
        st2 = st2.concat(Character.toString(c));
      }
      if(c==File.separatorChar){
        bs1 = bs1+1;
      }
    }
    l = st2.length();
    l = l-1;
    for(int i=0;i<=l;i++){
      c = st2.charAt(i);
      if(d==1){
        st4 = st4.concat(Character.toString(c));
      }else if(c!='.'){
        st3 = st3.concat(Character.toString(c));
      }else{
        d = d+1;
      }
    }
    System.out.println("Path: "+st1);
    System.out.println("File: "+st3);
    System.out.println("Extension: "+st4);
    sc.close();
  }
}