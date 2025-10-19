import java.util.Scanner;
import java.lang.String;
import java.lang.Character;
import java.io.File;
public class Filepath_name_extension_lastIndexOf {
  public static void main(String[] args) {
    int l, id=0, d=0;
    char c;
    String st1="", st2="", st3="", st4="";
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the filepath: ");
    //E:\BlueJ\String Manipulation\Filepath_name_extension.java
    String st = new String(sc.nextLine());
    System.out.println("Filepath: \n"+st);
    System.out.println("Length: "+st.length());
    id = st.lastIndexOf(File.separatorChar);
    System.out.println("Last index of File separator char: "+id);
    for(int i=0;i<=id;i++){
      c = st.charAt(i);
      st1 = st1.concat(Character.toString(c));
    }
    l = st.length();
    l = l-1;
    for(int i=id+1;i<=l;i++){
      c = st.charAt(i);
      st2 = st2.concat(Character.toString(c));
    }
    l = st2.length();
    l = l-1;
    System.out.println("Filename and Extension: "+st2);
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