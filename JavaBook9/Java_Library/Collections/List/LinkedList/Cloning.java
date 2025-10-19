import java.util.LinkedList;

public class Cloning{
  
  @SuppressWarnings("unchecked")
  public void methods(){
    LinkedList<Integer> ob1 = new LinkedList<Integer>();
    ob1.add(10);
    ob1.add(20);
    ob1.add(30);
    System.out.println("Integer Items in LinkedList 1 are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    LinkedList<Integer> ob2 = (LinkedList<Integer>)ob1.clone();
    System.out.println("Integer Items in LinkedList 2 are: ");
    for(Integer i: ob2){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Cloning ob = new Cloning();
    ob.methods();
  }
}