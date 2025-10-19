import java.lang.String;

public class String_Modifying{

  public void substring(String st, int start_Index, int end_Index){
    String st1 = "";
    System.out.println("\nSubstring");
    System.out.println("st="+st);
    st1 = st.substring(start_Index, end_Index);
    System.out.println("st1="+st1);
  }

  public void concat(String st1, String st2){
    String st3 = "";
    System.out.println("\nConcat");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    st3 = st1.concat(st2);
    System.out.println("st3="+st3);
  }

  public void replace(String st, char original, char replacement){
    System.out.println("\nReplace");
    System.out.println("st="+st);
    st = st.replace(original, replacement);
    System.out.println("st="+st);
  }

  public void trim(String st){
    System.out.println("\nTrim");
    System.out.println("st="+st);
    st = st.trim();
    System.out.println("st="+st);
  }
  
  public static void main(String[] args){
    String st = "JavaScript", st1 = "Java", st2 = "Script";
    int start_Index = 0, end_Index = 4;
    char old = 'a', new_char = 'o';
    String_Modifying ob = new String_Modifying();
    ob.substring(st, start_Index, end_Index);
    start_Index = 4;
    end_Index = st.length();
    ob.substring(st, start_Index, end_Index);
    ob.concat(st1, st2);
    st = "MalaYALAM";
    ob.replace(st, old, new_char);
    st = "   Java   ";
    ob.trim(st);
  }
}