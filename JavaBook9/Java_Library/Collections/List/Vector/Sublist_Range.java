import java.util.Vector;
import java.util.List;
import java.util.ListIterator;
import java.util.Iterator;

class MyVector<E> extends Vector<E>{
  public void removeRange(int from, int to){
    super.removeRange(from, to);
  }
} 

public class Sublist_Range{
  
  public void methods(){
    Vector<Integer> ob1 = new Vector<Integer>();
    ob1.add(10);
    ob1.add(20);
    ob1.add(30);
    ob1.add(40);
    ob1.add(50);
    System.out.println("Integer Items in Vector 1 are: ");
    ListIterator<Integer> ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    List<Integer> ob3 = ob1.subList(0, 3);
    Iterator<Integer> ob4 = ob3.iterator();
    System.out.println("Integer Items in List are: ");
    while(ob4.hasNext()){
      System.out.println(ob4.next());
    }
    //
    MyVector<Integer> ob5 = new MyVector<Integer>();
    ob5.add(10);
    ob5.add(20);
    ob5.add(30);
    ob5.add(40);
    ob5.add(50);
    System.out.println("Integer Items in Vector 2 are: ");
    ob2 = ob5.listIterator(ob5.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    ob5.removeRange(3, ob1.size());
    System.out.println("Integer Items in Vector 2 are: ");
    ob2 = ob5.listIterator(ob5.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
  }

  public static void main(String[] args){
    Sublist_Range ob = new Sublist_Range();
    ob.methods();
  }
}