import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Iterator;

public class Iteration{
  
  public void methods(){
    LinkedList<Integer> ob1 = new LinkedList<Integer>();
    ob1.addFirst(20);
    ob1.addLast(30);
    ob1.offerFirst(10);
    ob1.offerLast(40);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    System.out.println("Integer Items in LinkedList are: ");
    Iterator<Integer> ob2 = ob1.iterator();
    while(ob2.hasNext()){
      System.out.println(ob2.next());
    }
    //
    ListIterator<Integer> ob3 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in LinkedList are: ");
    while(ob3.hasPrevious()){
      System.out.println(ob3.previous());
    }
    //
    ob3 = ob1.listIterator(0);
    System.out.println("Integer Items in LinkedList are: ");
    while(ob3.hasNext()){
      System.out.println(ob3.next());
    }
    //
    ob2 = ob1.descendingIterator();
    System.out.println("Integer Items in LinkedList are: ");
    while(ob2.hasNext()){
      System.out.println(ob2.next());
    }
  }

  public static void main(String[] args){
    Iteration ob = new Iteration();
    ob.methods();
  }
}