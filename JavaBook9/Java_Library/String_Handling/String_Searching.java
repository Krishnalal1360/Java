import java.lang.String;

public class String_Searching{

  public void indexOf(String st, char c){
    int index = 0;
    System.out.println("\nIndexOf");
    System.out.println("st="+st);
    System.out.println("c="+c);
    index = st.indexOf(c);
    System.out.println("index="+index);
  }

  public void indexOf(String st, char c, int from_index){
    int index = 0;
    System.out.println("\nIndexOf");
    System.out.println("st="+st);
    System.out.println("c="+c);
    index = st.indexOf(c, from_index);
    System.out.println("index="+index);
  }

  public void indexOf(String st, char c, int begin_index, int end_index){
    int index = 0;
    System.out.println("\nIndexOf");
    System.out.println("st="+st);
    System.out.println("c="+c);
    index = st.indexOf(c, begin_index, end_index);
    System.out.println("index="+index);
  }

  public void indexOf(String st, String st1){
    int index = 0;
    System.out.println("\nIndexOf");
    System.out.println("st="+st);
    System.out.println("st1="+st1);
    index = st.indexOf(st1);
    System.out.println("index="+index);
  }

  public void indexOf(String st, String st1, int from_index){
    int index = 0;
    System.out.println("\nIndexOf");
    System.out.println("st="+st);
    System.out.println("st1="+st1);
    index = st.indexOf(st1, from_index);
    System.out.println("index="+index);
  }

  public void indexOf(String st, String st1, int begin_index, int end_index){
    int index = 0;
    System.out.println("\nIndexOf");
    System.out.println("st="+st);
    System.out.println("st1="+st1);
    index = st.indexOf(st1, begin_index, end_index);
    System.out.println("index="+index);
  }
  
  public static void main(String[] args){
    String st = "JavaScript", st1 = "Java";
    char c = 'a';
    int from_index = 0, begin_index = 0, end_index = 0;
    String_Searching ob = new String_Searching();
    ob.indexOf(st, c);
    from_index = 2;
    ob.indexOf(st, c, from_index);
    end_index = 3;
    ob.indexOf(st, c, begin_index, end_index);
    end_index = 2;
    c = 'v';
    ob.indexOf(st, c, begin_index, end_index);
    ob.indexOf(st, st1);
    st1 = "Python";
    ob.indexOf(st, st1);
    st1 = "Java";
    from_index = 0;
    ob.indexOf(st, st1, from_index);
    from_index = 1;
    ob.indexOf(st, st1, from_index);
    begin_index = 0;
    end_index = 3;
    ob.indexOf(st, st1, begin_index, end_index);
    end_index = 4;
    ob.indexOf(st, st1, begin_index, end_index);
  }
}
