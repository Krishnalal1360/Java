import java.util.LinkedList;

public class Bulk_Operations{
  
  public void methods(){
    LinkedList<Integer> ob1 = new LinkedList<Integer>();
    LinkedList<Integer> ob2 = new LinkedList<Integer>();
    LinkedList<Integer> ob3 = new LinkedList<Integer>();
    ob2.add(10);
    ob2.add(20);
    ob2.add(30);
    ob3.add(40);
    ob3.add(50);
    ob1.addAll(ob3);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    ob1.addAll(0, ob2);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    ob1.removeAll(ob3);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    ob1.retainAll(ob2);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    ob1.retainAll(ob3);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Bulk_Operations ob = new Bulk_Operations();
    ob.methods();
  }
}