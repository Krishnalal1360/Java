import java.util.List;
import java.util.ArrayList;

public class Removing{

  public void remove_method(){
    ArrayList<String> ob1 = new ArrayList<String>();
    ob1.add("USA");
    ob1.add(0,"UK");
    ob1.add("Germany");
    ob1.add("Italy");
    ob1.add("France");
    ob1.add("Japan");
    ob1.add("China");
    ob1.add("Russia");
    ob1.add("UAE");
    ob1.add("Singapore");
    ob1.add("Australia");
    ob1.add("Canada");
    ob1.add("New Zealand");
    ob1.add("Brazil");
    ob1.add("Argentina");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    System.out.println("Element removed at index 9: "+ob1.remove(9));
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    //
    ob1.add("USA");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    ob1.remove("USA");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    ob1.remove("USA");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    //
    List<String> ob2 = List.of("India", "Nepal", "Bhutan");
    ob1.addAll(ob2);
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    System.out.println("Items in List are: ");
    for(String i: ob2){
      System.out.println(i);
    }
    ob1.removeAll(ob2);
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    System.out.println("Items in List are: ");
    for(String i: ob2){
      System.out.println(i);
    }
    //
    ob1.retainAll(ob2);
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    System.out.println("Items in List are: ");
    for(String i: ob2){
      System.out.println(i);
    }
    //
    ob1.add("A");
    ob1.add("B");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    ob1.clear();
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
  }
  
  public static void main(String[] args){
    Removing ob = new Removing();
    ob.remove_method();
  }
}