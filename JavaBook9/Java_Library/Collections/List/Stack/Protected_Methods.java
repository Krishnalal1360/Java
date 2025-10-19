import java.util.Stack;
import java.util.ListIterator;
import java.util.Vector;

class MyVector<E> extends Vector<E>{
  public void removeRange(int from, int to){
    super.removeRange(from, to);
  }
}

public class Protected_Methods{
  
  public void methods(){
    Stack<Integer> ob1 = new Stack<Integer>();
    ob1.push(10);
    ob1.addElement(20);
    ob1.insertElementAt(30, 2);
    ob1.add(40);
    ob1.add(4, 50);
    ListIterator<Integer> ob2 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Stack are: ");
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    MyVector<Integer> ob3 = new MyVector<Integer>();
    ob3.add(100);
    ob3.add(200);
    ob3.add(300);
    ob3.add(400);
    ob3.add(500);
    System.out.println("Integer Items in Vector are: ");
    ob2 = ob3.listIterator(ob3.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    ob3.removeRange(3, 5);
    System.out.println("Integer Items in Vector are: ");
    ob2 = ob3.listIterator(ob3.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
  }

  public static void main(String[] args){
    Protected_Methods ob = new Protected_Methods();
    ob.methods();
  }
}