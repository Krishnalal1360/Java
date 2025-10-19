import java.util.LinkedList;

public class Array_Conversion{
  
  public void methods(){
    LinkedList<Integer> ob1 = new LinkedList<Integer>();
    ob1.addFirst(20);
    ob1.addLast(30);
    ob1.offerFirst(10);
    ob1.offerLast(40);
    System.out.println("Integer Items in LinkedList 1 are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    Object ar1[] = new Object[ob1.size()];
    ar1 = ob1.toArray();
    System.out.println("Integer Items in Object array are: ");
    for(Object i: ar1){
      System.out.println(i);
    }
    LinkedList<Integer> ob2 = new LinkedList<Integer>();
    ob2.addFirst(20);
    ob2.addLast(30);
    ob2.offerFirst(10);
    ob2.offerLast(40);
    System.out.println("Integer Items in LinkedList 2 are: ");
    for(Integer i: ob2){
      System.out.println(i);
    }
    Integer ar2[] = new Integer[ob1.size()];
    ob2.toArray(ar2);
    System.out.println("Integer Items in Integer array are: ");
    for(Integer i: ar2){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Array_Conversion ob = new Array_Conversion();
    ob.methods();
  }
}