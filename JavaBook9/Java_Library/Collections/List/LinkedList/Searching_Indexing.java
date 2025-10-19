import java.util.LinkedList;

public class Searching_Indexing{
  
  public void methods(){
    LinkedList<Integer> ob1 = new LinkedList<Integer>();
    ob1.addFirst(20);
    ob1.addLast(30);
    ob1.offerFirst(10);
    ob1.offerLast(40);
    ob1.addLast(30);
    ob1.addLast(20);
    ob1.offerLast(10);
    System.out.println("Integer Items in LinkedList 1 are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    System.out.println("Index of 10: "+ob1.indexOf(10));
    System.out.println("Index of 20: "+ob1.indexOf(20));
    System.out.println("Index of 30: "+ob1.indexOf(30));
    System.out.println("Index of 40: "+ob1.indexOf(40));
    System.out.println("Index of 50: "+ob1.indexOf(50));
    //
    System.out.println("Last Index of 10: "+ob1.lastIndexOf(10));
    System.out.println("Last Index of 20: "+ob1.lastIndexOf(20));
    System.out.println("Last Index of 30: "+ob1.lastIndexOf(30));
    System.out.println("Last Index of 40: "+ob1.lastIndexOf(40));
    System.out.println("Last Index of 50: "+ob1.lastIndexOf(50));
    //
    LinkedList<Integer> ob2 = new LinkedList<Integer>();
    ob2.addFirst(30);
    ob2.addLast(20);
    ob2.offerFirst(40);
    ob2.offerLast(10);
    System.out.println("Integer Items in LinkedList 2 are: ");
    for(Integer i: ob2){
      System.out.println(i);
    }
    System.out.println("ob1 contains ob2: "+ob1.containsAll(ob2));
    System.out.println("ob2 contains ob1: "+ob2.containsAll(ob1));
  }

  public static void main(String[] args){
    Searching_Indexing ob = new Searching_Indexing();
    ob.methods();
  }
}