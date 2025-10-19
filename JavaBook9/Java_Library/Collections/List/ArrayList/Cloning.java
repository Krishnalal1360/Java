import java.util.ArrayList;

public class Cloning{
  
  public void cloning_method(){
    ArrayList<String> ob1 = new ArrayList<String>();
    ob1.add("A");
    ob1.add("B");
    ob1.add("C");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    @SuppressWarnings("unchecked")
    ArrayList<String> ob2 = (ArrayList<String>) ob1.clone();
    System.out.println("Items in clone ArrayList are: ");
    for(String i: ob2){
      System.out.println(i);
    }
    ob2.remove("C");
    System.out.println("Items in clone ArrayList are: ");
    for(String i: ob2){
      System.out.println(i);
    }
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Cloning ob = new Cloning();
    ob.cloning_method();
  }
}