import java.util.LinkedList;

public class Queue_Operations{

  public void methods(){
    LinkedList<Integer> ob1 = new LinkedList<Integer>();
    ob1.add(10);
    ob1.add(20);
    ob1.add(30);
    System.out.println("Integer Items in LinkedList 1 are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    ob1.offer(40);
    ob1.offer(50);
    System.out.println("Integer Items in LinkedList 1 are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    LinkedList<Integer> ob2 = new LinkedList<Integer>();  
    System.out.println("Integer Items in LinkedList 2 are: ");
    for(Integer i: ob2){
      System.out.println(i);
    }
    //
    System.out.println("Element polled at index 0: "+ob1.poll());
    System.out.println("Element polled at index 0: "+ob2.poll());
    System.out.println("Integer Items in LinkedList 1 are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    System.out.println("Integer Items in LinkedList 2 are: ");
    for(Integer i: ob2){
      System.out.println(i);
    }
    //
    System.out.println("Element removed at index 0: "+ob1.remove());
    //System.out.println("Element removed at index 0: "+ob2.remove()); NoSuchElementException
    //
    System.out.println("Element peeked at index 0: "+ob1.peek());
    System.out.println("Element peeked at index 0: "+ob2.peek());
    //
    System.out.println("Element at index 0: "+ob1.element());
    //System.out.println("Element at index 0: "+ob2.element()); NoSuchElementException
  }
  
  public static void main(String[] args){
    Queue_Operations ob = new Queue_Operations();
    ob.methods();
  }
}