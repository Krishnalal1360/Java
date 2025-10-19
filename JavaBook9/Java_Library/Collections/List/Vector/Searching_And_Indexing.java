import java.util.Vector;
import java.util.ListIterator;
public class Searching_And_Indexing{
  
  public void methods(){
    Vector<Integer> ob1 = new Vector<Integer>();
    ob1.addElement(10);
    ob1.addElement(20);
    ob1.addElement(30);
    ob1.insertElementAt(20, 3);
    ob1.insertElementAt(10, 4);
    System.out.println("Integer Items in Vector are: ");
    ListIterator<Integer> ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    System.out.println("Index of 10: "+ob1.indexOf(10));
    System.out.println("Index of 20: "+ob1.indexOf(20));
    //
    System.out.println("Index of 10 after 0: "+ob1.indexOf(10, 1));
    System.out.println("Index of 20 after 1: "+ob1.indexOf(20, 2));
    //
    System.out.println("Last Index of 10: "+ob1.lastIndexOf(10));
    System.out.println("Last Index of 20: "+ob1.lastIndexOf(20));
    //
    System.out.println("Last Index of 10 before 4: "+ob1.lastIndexOf(10, 3));
    System.out.println("Last Index of 20 before 3: "+ob1.lastIndexOf(20, 2));
    //
    Vector<Integer> ob3 = new Vector<Integer>();
    ob3.addElement(10);
    ob3.addElement(20);
    ob3.addElement(30);
    ob3.addElement(40);
    System.out.println("Integer Items in Vector are: ");
    ob2 = ob3.listIterator(ob3.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    System.out.println("ob1 contains ob3: "+ob1.containsAll(ob3));
  }

  public static void main(String[] args){
    Searching_And_Indexing ob = new Searching_And_Indexing();
    ob.methods();
  }
}