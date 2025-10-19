import java.util.LinkedList;

public class Stack_Operations{
  
  public void methods(){
    LinkedList<Integer> ob1 = new LinkedList<Integer>();
    ob1.push(10);
    ob1.push(20);
    ob1.push(30);
    System.out.println("Integer Items in LinkedList 1 are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    System.out.println("Element popped at last/top index: "+ob1.pop());
    System.out.println("Integer Items in LinkedList 1 are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    System.out.println("Element peeked at top index: "+ob1.peek());
    //
    System.out.println("Element at index 0: "+ob1.get(0));
    //
    System.out.println("Is Empty: "+ob1.isEmpty());
    //
    System.out.println("Size: "+ob1.size());
  }

  public static void main(String[] args){
    Stack_Operations ob = new Stack_Operations();
    ob.methods();
  }
}