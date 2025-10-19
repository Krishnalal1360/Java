import java.util.List;
import java.util.ArrayList;

public class Accessing{
  
  public void access_method(){
    ArrayList<String> ob = new ArrayList<String>();
    ob.add("Java");
    ob.add(1, "Python");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob){
      System.out.println(i);
    }
    System.out.println("Item at index 0 is: "+ob.get(0));
    System.out.println("Item at index 1 is: "+ob.get(1));
    //System.out.println("Item at index 2 is: "+ob.get(2));
    List<String> ob1 = List.of("C++", "JavaScript");
    ob.addAll(2, ob1);
    System.out.println("Items in ArrayList are: ");
    for(String i: ob){
      System.out.println(i);
    }
    System.out.println("Item at index 0 is: "+ob.get(0));
    System.out.println("Item at index 1 is: "+ob.get(1));
    System.out.println("Item at index 2 is: "+ob.get(2));
    System.out.println("Item at index 3 is: "+ob.get(3));
    //System.out.println("Item at index 4 is: "+ob.get(4));
  }

  public static void main(String args[]){
    Accessing ob = new Accessing();
    ob.access_method();
  }
}
