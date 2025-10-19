import java.util.Vector;
import java.util.ListIterator;

public class Bulk_Operations{
  
  public void methods(){
    Vector<Integer> ob1 = new Vector<Integer>();
    ob1.add(10);
    ob1.add(20);
    ob1.add(30);
    System.out.println("Integer Items in Vector 1 are: ");
    ListIterator<Integer> ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    Vector<Integer> ob3 = new Vector<Integer>();
    ob3.add(40);
    ob3.add(50);
    System.out.println("Integer Items in Vector 2 are: ");
    ob2 = ob3.listIterator(ob3.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    ob1.addAll(ob3);
    System.out.println("Integer Items in Vector 1 are: ");
    ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    ob1.addAll(0, ob3);
    System.out.println("Integer Items in Vector 1 are: ");
    ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    ob1.removeAll(ob3);
    System.out.println("Integer Items in Vector 1 are: ");
    ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    ob3.add(0, 30);
    ob1.retainAll(ob3);
    System.out.println("Integer Items in Vector 1 are: ");
    ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
  }

  public static void main(String[] args){
    Bulk_Operations ob = new Bulk_Operations();
    ob.methods();
  }
}
