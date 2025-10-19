import java.util.ArrayList;
import java.util.List;

public class SubListing{
  
  public void sublist_method(){
    ArrayList<String> ob1 = new ArrayList<String>();
    ob1.add("A");
    ob1.add("B");
    ob1.add("C");
    ob1.add("D");
    ob1.add("E");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    List<String> ob2 = ob1.subList(0, 3);
    System.out.println("Items in SubList are: ");
    for(String i: ob2){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    SubListing ob = new SubListing();
    ob.sublist_method();
  }
}