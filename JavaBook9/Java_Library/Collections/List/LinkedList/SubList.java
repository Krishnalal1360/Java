import java.util.LinkedList;
import java.util.List;

public class SubList{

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
    List<Integer> ob2 = ob1.subList(0, 3);
    System.out.println("Integer Items in SubList are: ");
    for(Integer i: ob2){
      System.out.println(i);
    }
  }
  
  public static void main(String[] args){
    SubList ob = new SubList();
    ob.methods();
  }
}
