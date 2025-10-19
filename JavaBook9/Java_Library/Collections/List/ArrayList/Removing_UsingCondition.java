import java.util.ArrayList;

public class Removing_UsingCondition{
  
  public void remove_method(){
    ArrayList<String> ob1 = new ArrayList<String>();
    ob1.add("Java");
    ob1.add("Python");
    ob1.add("C++");
    ob1.add("C#");
    ob1.add("JavaScript");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    ob1.removeIf(object -> object.startsWith("C"));
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Removing_UsingCondition ob = new Removing_UsingCondition();
    ob.remove_method();
  }
}