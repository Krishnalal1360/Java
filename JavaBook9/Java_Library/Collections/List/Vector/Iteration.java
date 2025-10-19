import java.util.Vector;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Enumeration;

public class Iteration{
  
  public void methods(){
    Vector<Integer> ob1 = new Vector<Integer>();
    ob1.addElement(10);
    ob1.addElement(20);
    ob1.addElement(30);
    ob1.addElement(40);
    ob1.addElement(50);
    System.out.println("Integer Items in Vector are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    Iterator<Integer> ob2 = ob1.iterator();
    System.out.println("Integer Items in Vector are: ");
    while(ob2.hasNext()){
      System.out.println(ob2.next());
    }
    //
    ListIterator<Integer> ob3 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Vector are: ");
    while(ob3.hasPrevious()){
      System.out.println(ob3.previous());
    }
    //
    ListIterator<Integer> ob4 = ob1.listIterator(2);
    System.out.println("Integer Items in Vector are: ");
    while(ob4.hasNext()){
      System.out.println(ob4.next());
    }
    //
    Enumeration<Integer> ob5 = ob1.elements();
    System.out.println("Integer Items in Vector are: ");
    while(ob5.hasMoreElements()){
      System.out.println(ob5.nextElement());
    }
  }

  public static void main(String[] args){
    Iteration ob = new Iteration();
    ob.methods();
  }
}