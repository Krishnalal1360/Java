import java.util.ArrayList;
import java.util.Comparator;

public class Sorting{
  
  public void sort_method(){
    ArrayList<String> ob1 = new ArrayList<String>();
    ob1.add("A");
    ob1.add("a");
    ob1.add("B");
    ob1.add("b");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    ob1.sort(Comparator.naturalOrder());
    System.out.println("After ascending sort, Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    //
    ob1.sort(Comparator.reverseOrder());
    System.out.println("After descending sort, Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Sorting ob = new Sorting();
    ob.sort_method();
  }
}