import java.util.ArrayList;

public class EnsuringCapacity{
  
  public void ensureCapacity_method(){
    ArrayList<String> ob1 = new ArrayList<String>();
    ob1.ensureCapacity(3);
    System.out.println("Size before adding: "+ob1.size());
    ob1.add("A");
    ob1.add("B");
    ob1.add("C");
    ob1.add("D");
    ob1.add("E");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    System.out.println("Size: "+ob1.size());
    //
    ob1.remove("D");
    ob1.remove("E");
    ob1.trimToSize();
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    System.out.println("Size: "+ob1.size());
  }

  public static void main(String[] args){
    EnsuringCapacity ob = new EnsuringCapacity();
    ob.ensureCapacity_method();
  }
}