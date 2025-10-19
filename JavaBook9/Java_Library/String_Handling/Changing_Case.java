import java.lang.String;

public class Changing_Case{
  
  public void lowerCase(String st){
    System.out.println("\nLower Case");
    System.out.println("st="+st);
    st = st.toLowerCase();
    System.out.println("st="+st);
  }

  public void upperCase(String st){
    System.out.println("\nUpper Case");
    System.out.println("st="+st);
    st = st.toUpperCase();
    System.out.println("st="+st);
  }

  public static void main(String[] args){
    String st = "Java";
    Changing_Case ob = new Changing_Case();
    ob.lowerCase(st);
    st = "JAVA";
    ob.lowerCase(st);
    st = "Java";
    ob.upperCase(st);
    st = "java";
    ob.upperCase(st);
  }
}