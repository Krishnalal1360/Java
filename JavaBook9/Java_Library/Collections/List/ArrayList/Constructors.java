//import java.lang.Iterable;
//import java.util.Collection;
import java.util.List;
import java.util.ArrayList;

public class Constructors{

  public static void main(String[] args) {
    ArrayList<String> ob1 = new ArrayList<String>();
    ob1.add("List");
    ob1.add("Queue");
    ob1.add("Set");
    System.out.println("Items in ArrayList1 are: ");
    for(String i: ob1){
      System.out.println(i);
    }

    List<String> ob = List.of("List", "Queue", "Set");
    ArrayList<String> ob2 = new ArrayList<String>(ob);
    System.out.println("Items in ArrayList2 are: ");
    for(String i: ob2){
      System.out.println(i);
    }

    ArrayList<String> ob3 = new ArrayList<String>(4);
    ob3.add("ArrayList");
    ob3.add("LinkedList");
    ob3.add("Vector");
    ob3.add("Stack");
    System.out.println("Items in ArrayList3 are: ");
    for(String i: ob3){
      System.out.println(i);
    }
  }
}