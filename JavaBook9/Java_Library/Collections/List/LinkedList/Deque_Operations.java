import java.util.LinkedList;

public class Deque_Operations{

  public void insertion_methods(){
    System.out.println("\nInsertion");
    LinkedList<Integer> ob1 = new LinkedList<Integer>();
    ob1.addFirst(10);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    ob1.addLast(20);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    System.out.println("Element 30 added at first: "+ob1.offerFirst(30));
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    System.out.println("Element 40 added at last: "+ob1.offerLast(40));
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
  }

  public void removal_methods(){
    System.out.println("\nRemoval");
    LinkedList<Integer> ob1 = new LinkedList<Integer>();
    ob1.addFirst(20);
    ob1.addLast(30);
    ob1.offerFirst(10);
    ob1.offerLast(40);
    System.out.println("Integer Items in LinkedList 1 are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    LinkedList<Integer> ob2 = new LinkedList<Integer>();
    System.out.println("Integer Items in LinkedList 2 are: ");
    for(Integer i: ob2){
      System.out.println(i);
    }
    System.out.println("Element polled at index 0 of ob1: "+ob1.pollFirst());
    System.out.println("Element polled at last index of ob1: "+ob1.pollLast());
    System.out.println("Element polled at index 0 of ob2: "+ob2.pollFirst());
    System.out.println("Element polled at last index of ob2: "+ob2.pollLast());
    System.out.println("Integer Items in LinkedList 1 are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    System.out.println("Integer Items in LinkedList 2 are: ");
    for(Integer i: ob2){
      System.out.println(i);
    }
    //
    System.out.println("Element removed at index 0 of ob1: "+ob1.removeFirst());
    System.out.println("Element removed at last index of ob1: "+ob1.removeLast());
    //System.out.println("Element removed at index 0 of ob2: "+ob2.removeFirst()); NoSuchElementException
    //System.out.println("Element removed at last index of ob2: "+ob2.removeLast()); NoSuchElementException
    System.out.println("Integer Items in LinkedList 1 are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    System.out.println("Integer Items in LinkedList 2 are: ");
    for(Integer i: ob2){
      System.out.println(i);
    }
  }

  public void retrieval_methods(){
    System.out.println("\nRetrieval");
    LinkedList<Integer> ob1 = new LinkedList<Integer>();
    ob1.addFirst(10);
    ob1.addLast(20);
    ob1.addLast(30);
    ob1.addLast(40);
    ob1.addLast(50);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    LinkedList<Integer> ob2 = new LinkedList<Integer>();
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob2){
      System.out.println(i);
    }
    System.out.println("Element at index 0: "+ob1.peekFirst());
    System.out.println("Element at last index: "+ob1.peekLast());
    System.out.println("Element at index 0: "+ob2.peekFirst());
    System.out.println("Element at last index: "+ob2.peekLast());
    //
    System.out.println("Element at index 0 of ob1: "+ob1.getFirst());
    System.out.println("Element at last index of ob1: "+ob1.getLast());
    //System.out.println("Element at index 0 of ob2: "+ob2.getFirst()); NoSuchElementException
    //System.out.println("Element at last index of ob2: "+ob2.getLast()); NoSuchElementException
  }

  public static void main(String[] args){
    Deque_Operations ob = new Deque_Operations();
    ob.insertion_methods();
    ob.removal_methods();
    ob.retrieval_methods();
  }
}