import java.util.ArrayList;

public class Replacing{
  
  public void replace_method(){
    ArrayList<String> ob1 = new ArrayList<String>();
    ob1.add("A");
    ob1.add("B");
    ob1.add("C");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    ob1.replaceAll(letter -> letter.toLowerCase());
    System.out.println("Items in ArrayList after replacing are: ");
    for(String i: ob1){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Replacing ob = new Replacing();
    ob.replace_method();
  }
}