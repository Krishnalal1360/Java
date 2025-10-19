/*
 * JDK 8 adds a new method to String called join( ). It is used to concatenate two or more
strings, separating each string with a delimiter, such as a space or a comma. It has two
forms. Its first is shown here:
static String join(CharSequence delim, CharSequence . . . strs)
Here, delim specifies the delimiter used to separate the character sequences specified by strs.
Because String implements the CharSequence interface, strs can be a list of strings.
 */

import java.lang.String;

public class String_Joining{

  public void join(String st1, String st2){
    String st3 = "";
    System.out.println("\nJoin");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    st3 = String.join(" ", st1, st2);
    System.out.println("st3="+st3);
  }

  public void join(String st1, String st2, String st3){
    String st4 = "";
    System.out.println("\nJoin");
    st4 = String.join(", ", st1, st2, st3);
    System.out.println("st4 = "+st4);
  }

  public static void main(String[] args){
    String st1 = "Java", st2 = "Script", st3 = "";
    String_Joining ob = new String_Joining();
    ob.join(st1, st2);
    st1 = "Java";
    st2 = "Python";
    st3 = "JavaScript";
    ob.join(st1, st2, st3);
  }
}