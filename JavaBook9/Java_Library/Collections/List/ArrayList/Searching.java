import java.util.List;
import java.util.ArrayList;

public class Searching{

  public void search_method(){
    ArrayList<String> ob1 = new ArrayList<String>();
    ob1.add("A");
    ob1.add("B");
    ob1.add("B");
    ob1.add("A");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    //
    System.out.println("Index of first A: "+ob1.indexOf("A"));
    System.out.println("Index of first B: "+ob1.indexOf("B"));
    System.out.println("Index of first C: "+ob1.indexOf("C"));
    // 
    System.out.println("Index of last A: "+ob1.lastIndexOf("A"));
    System.out.println("Index of last B: "+ob1.lastIndexOf("B"));
    System.out.println("Index of last C: "+ob1.lastIndexOf("C"));
    //
    System.out.println("ob1 contains A: "+ob1.contains("A"));
    System.out.println("ob1 contains B: "+ob1.contains("B"));
    System.out.println("ob1 contains C: "+ob1.contains("C"));
    //
    List<String> ob2 = List.of("A", "B");
    List<String> ob3 = List.of("B", "A");
    List<String> ob4 = List.of("A", "B", "C");
    System.out.println("ob1 containsAll ob2: "+ob1.containsAll(ob2));
    System.out.println("ob1 containsAll ob3: "+ob1.containsAll(ob3));
    System.out.println("ob1 containsAll ob4: "+ob1.containsAll(ob4));
  }
  
  public static void main(String[] args){
    Searching ob = new Searching();
    ob.search_method();
  }
}