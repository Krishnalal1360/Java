import java.util.List;
import java.util.ArrayList;

public class Updating{
  
  public void update_method(){
    ArrayList<String> ob1 = new ArrayList<String>();
    ob1.add("Java");
    ob1.add(0, "Python");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    //
    ob1.set(0, "Java");
    ob1.set(1, "Python");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    //
    List<String> ob2 = List.of("C++", "JavaScript");
    ob1.addAll(1, ob2);
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    ob1.set(0, "Java");
    ob1.set(1, "JavaScript");
    ob1.set(2, "Python");
    ob1.set(3, "C++");
    //ob1.set(4, "C");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Updating ob = new Updating();
    ob.update_method();
  }
}