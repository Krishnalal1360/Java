import java.util.List;
import java.util.ArrayList;

public class Converting_ToArray{

  public void convert_method(){
    List<String> ob1 = List.of("A", "B", "C");
    ArrayList<String> ob2 = new ArrayList<String>();
    ob2.add("a");
    ob2.add("b");
    ob2.add("c");
    System.out.println("Items in List are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    System.out.println("Items in ArrayList are: ");
    for(String i: ob2){
      System.out.println(i);
    }
    Object ar1[] = ob1.toArray();
    Object ar2[] = ob2.toArray();
    System.out.println("Items in Object Array1 are: ");
    for(Object i: ar1){
      System.out.println(i);
    }
    System.out.println("Items in Object Array2 are: ");
    for(Object i: ar2){
      System.out.println(i);
    }
    //
    String arr1[] = ob1.toArray(new String[ob1.size()]);
    String arr2[] = ob2.toArray(new String[ob2.size()]);
    System.out.println("Items in String Array1 are: ");
    for(String i: arr1){
      System.out.println(i);
    }
    System.out.println("Items in String Array2 are: ");
    for(String i: arr2){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Converting_ToArray ob = new Converting_ToArray();
    ob.convert_method();
  }
}