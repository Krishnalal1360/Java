//import java.util.Vector;
import java.util.Stack;
import java.util.ListIterator;

public class Vector_Legacy_Methods{
  
  public void methods(){
    Stack<Integer> ob1 = new Stack<Integer>();
    ob1.push(10);
    ob1.addElement(20);
    ob1.insertElementAt(30, 2);
    ob1.add(40);
    ob1.add(4, 50);
    Stack<Integer> ob2 = new Stack<Integer>();
    ob2.add(60);
    Stack<Integer> ob3 = new Stack<Integer>();
    ob3.add(70);
    ob1.addAll(ob2);
    ob1.addAll(6, ob3);
    ListIterator<Integer> ob4 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Stack are: ");
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    //
    System.out.println("Popped Item is: "+ob1.pop());
    ob4 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Stack are: ");
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    ob1.removeElementAt(ob1.size()-1);
    ob4 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Stack are: ");
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    ob1.addElement(40);
    ob1.addElement(30);
    ob1.addElement(20);
    ob1.addElement(10);
    ob4 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Stack are: ");
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    System.out.println("Is Item 10 removed: "+ob1.removeElement(10));
    ob4 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Stack are: ");
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    System.out.println("Is Item 20 removed: "+ob1.removeElement(20));
    System.out.println("Is Item 30 removed: "+ob1.removeElement(30));
    System.out.println("Is Item 40 removed: "+ob1.removeElement(40));
    ob4 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Stack are: ");
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    ob1.removeAllElements();
    System.out.println("Integer Items in Stack are: ");
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    ob1.add(10);
    ob1.add(20);
    ob1.add(30);
    System.out.println("Integer Items in Stack are: ");
    ob4 = ob1.listIterator(ob1.size());
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    ob1.clear();
    System.out.println("Integer Items in Stack are: ");
    ob4 = ob1.listIterator(ob1.size());
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    //
    ob1.push(10);
    ob1.push(20);
    ob1.push(30);
    ob1.push(40);
    ob1.push(50);
    ob4 = ob1.listIterator(ob1.size());
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    System.out.println("Element at top: "+ob1.peek());
    System.out.println("Search Item 10: "+ob1.search(10));
    System.out.println("Search Item 20: "+ob1.search(50));
    System.out.println("Element at index 0: "+ob1.elementAt(0));
    System.out.println("Element at index 4: "+ob1.elementAt(ob1.size()-1));
    //System.out.println("Element at index 5: "+ob1.elementAt(ob1.size())); ArrayIndexOutOfBoundsException
    System.out.println("First element is: "+ob1.firstElement());
    System.out.println("Last element is: "+ob1.lastElement());
    System.out.println("Element at index 1: "+ob1.get(1));
    System.out.println("Index of element 30: "+ob1.indexOf(30));
    ob1.add(40);
    ob1.add(30);
    ob1.add(20);
    ob1.add(10);
    ob4 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Stack are: ");
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    System.out.println("Index of element 40: "+ob1.lastIndexOf(40));
    //
    ob1.setElementAt(60, 5);
    ob1.setElementAt(70, 6);
    ob1.setElementAt(80, 7);
    ob1.setElementAt(90, 8);
    System.out.println("Integer Items in Stack are: ");
    ob4 = ob1.listIterator(ob1.size());
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    ob1.set(0, 100);
    ob4 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Stack are: ");
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    ob1.set(0, 10);
    ob4 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Stack are: ");
    while(ob4.hasPrevious()){
      System.out.println(ob4.previous());
    }
    //
    Object ar1[] = new Object[ob1.size()];
    ob1.copyInto(ar1);
    System.out.println("Items in Object array are: ");
    for(Object i: ar1){
      System.out.println(i);
    }
    Integer ar2[] = new Integer[ob1.size()];
    ob1.copyInto(ar2);
    System.out.println("Items in Integer array are: ");
    for(Integer i: ar2){
      System.out.println(i);
    }
    Object ar3[] = new Object[ob1.size()];
    ob1.toArray(ar3);
    System.out.println("Items in Object array are: ");
    for(Object i: ar3){
      System.out.println(i);
    }
    Integer ar4[] = new Integer[ob1.size()];
    ob1.toArray(ar4);
    System.out.println("Items in Integer array are: ");
    for(Integer i: ar4){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Vector_Legacy_Methods ob = new Vector_Legacy_Methods();
    ob.methods();
  }
}