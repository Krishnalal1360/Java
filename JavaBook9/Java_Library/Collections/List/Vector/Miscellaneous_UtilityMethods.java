import java.util.Vector;
import java.util.ListIterator;

public class Miscellaneous_UtilityMethods{
  
  public void methods(){
    Vector<Integer> ob1 = new Vector<Integer>();
    ob1.add(10);
    ob1.add(20);
    ob1.add(30);
    ob1.add(40);
    ob1.add(50);
    ListIterator<Integer> ob2 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Vector 1 are: ");
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    Object ar1[] = new Object[ob1.size()];
    ob1.copyInto(ar1);
    System.out.println("Integer Items in Object array are: ");
    for(Object i: ob1){
      System.out.println(i);
    }
    Vector<Integer> ob3 = new Vector<Integer>();
    ob3.add(10);
    ob3.add(20);
    ob3.add(30);
    ob3.add(40);
    ob3.add(50);
    ob2 = ob3.listIterator(ob3.size());
    System.out.println("Integer Items in Vector 2 are: ");
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    Integer ar2[] = new Integer[ob3.size()];
    ob3.copyInto(ar2);
    System.out.println("Integer Items in Integer array are: ");
    for(Integer i: ob3){
      System.out.println(i);
    }
    //
    System.out.println("First Element in ob1: "+ob1.firstElement());
    //
    System.out.println("Last Element in ob1: "+ob1.lastElement());
    //
    ob1.insertElementAt(60, ob1.size());
    ob2 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Vector 1 are: ");
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    ob1.addElement(70);
    ob2 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Vector 1 are: ");
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    ob1.removeElement((Integer)70);
    ob2 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Vector 1 are: ");
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    ob1.removeElementAt(ob1.size()-1);
    ob2 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Vector 1 are: ");
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    ob1.removeAllElements();
    ob2 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Vector 1 are: ");
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    System.out.println("Is Empty: "+ob1.isEmpty());
    //
    //ob1.add(100);
    //ob1.add(200);
    //ob1.add(300);
    ob1.setSize(3);
    ob1.setElementAt(10, 0);
    ob1.setElementAt(20, 1);
    ob1.setElementAt(30, 2);
    ob2 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Vector 1 are: ");
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    System.out.println("Element at index 0: "+ob1.elementAt(0));
    System.out.println("Element at index 1: "+ob1.elementAt(1));
    System.out.println("Element at index 2: "+ob1.elementAt(2));
  }

  public static void main(String[] args){
    Miscellaneous_UtilityMethods ob = new Miscellaneous_UtilityMethods();
    ob.methods();
  }
}
