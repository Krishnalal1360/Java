import java.util.LinkedList;

public class Remove_Specific_Occurrence{
  
  public void methods(){
    LinkedList<Integer> ob1 = new LinkedList<Integer>();
    ob1.addFirst(20);
    ob1.addLast(30);
    ob1.offerFirst(10);
    ob1.offerLast(20);
    ob1.offerLast(10);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    System.out.println("Remove First Occurrence of 10: "+ob1.removeFirstOccurrence(10));
    System.out.println("Remove First Occurrence of 20: "+ob1.removeFirstOccurrence(20));
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    ob1.addFirst(20);
    ob1.addFirst(10);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    System.out.println("Remove Last Occurrence of 10: "+ob1.removeLastOccurrence(10));
    System.out.println("Remove Last Occurrence of 20: "+ob1.removeLastOccurrence(20));
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Remove_Specific_Occurrence ob = new Remove_Specific_Occurrence();
    ob.methods();
  }
}