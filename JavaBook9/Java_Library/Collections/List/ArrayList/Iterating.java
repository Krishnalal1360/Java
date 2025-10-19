import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.List;
import java.util.Arrays;

public class Iterating{
  
  public void iterating_method(){
    ArrayList<String> ob1 = new ArrayList<String>();
    ob1.add("Red");
    ob1.add("Orange");
    ob1.add("Yellow");
    ob1.add("Green");
    ob1.add("Blue");
    ob1.add("Indigo");
    ob1.add("Violet");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    Iterator<String> ob2 = ob1.iterator();
    System.out.println("Items in ArrayList are: ");
    while(ob2.hasNext()){
      System.out.println(ob2.next());
    }
    //
    ListIterator<String> ob3 = ob1.listIterator();
    System.out.println("Items in ArrayList are: ");
    while(ob3.hasNext()){
      System.out.println(ob3.next());
    }
    //
    System.out.println("Items in ArrayList in reverse order are: ");
    while(ob3.hasPrevious()){
      System.out.println(ob3.previous());
    }
    //
    while(ob3.hasNext()){
      System.out.println("\nElement: "+ob3.next());
      System.out.println("Previous Index: "+ob3.previousIndex());
      System.out.println("Next Index: "+ob3.nextIndex());
    }
    //
    ListIterator<String> ob4 = ob1.listIterator(2);
    System.out.println("Items in ArrayList from index 2 are: ");
    while(ob4.hasNext()){
      System.out.println(ob4.next());
    }
    //
    List<String> ob5 = Arrays.asList("Java", "Python", "C++", "Rust");
    System.out.println("Items in List are: ");
    ob5.forEach(item -> {
      System.out.println("Item: "+item);
    });
  }

  public static void main(String[] args){
    Iterating ob = new Iterating();
    ob.iterating_method();  
  }
}