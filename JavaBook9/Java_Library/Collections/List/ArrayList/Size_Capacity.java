import java.util.ArrayList;

public class Size_Capacity{
  
  public void sizeCapacity_method(){
    ArrayList<String> ob1 = new ArrayList<String>();
    ob1.add("A");
    ob1.add("B");
    ob1.add("C");
    System.out.println("Items in ArrayList are: ");
    for(String i: ob1){
      System.out.println(i);
    }
    ArrayList<String> ob2 = new ArrayList<String>();
    System.out.println("Items in ArrayList are: ");
    for(String i: ob2){
      System.out.println(i);
    }
    //
    System.out.println("Size of ob1: "+ob1.size());
    System.out.println("Size of ob2: "+ob2.size());
    //
    System.out.println("ob1 is Empty: "+ob1.isEmpty());
    System.out.println("ob2 is Empty: "+ob2.isEmpty());
  }

  public static void main(String[] args) {
    Size_Capacity ob = new Size_Capacity();
    ob.sizeCapacity_method();
  }
}