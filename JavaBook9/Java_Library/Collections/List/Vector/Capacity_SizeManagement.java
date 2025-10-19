import java.util.Vector;
import java.util.ListIterator;

public class Capacity_SizeManagement{
  
  public void methods(){
    Vector<Integer> ob1 = new Vector<Integer>();
    System.out.println("Size: "+ob1.size());
    System.out.println("Capacity: "+ob1.capacity());
    System.out.println("Is Empty: "+ob1.isEmpty());
    ob1.addElement(10);
    ob1.addElement(20);
    ob1.addElement(30);
    ob1.addElement(40);
    ob1.addElement(50);
    System.out.println("Integer Items in Vector are: ");
    ListIterator<Integer> ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    ob1.ensureCapacity(6);
    System.out.println("Size: "+ob1.size());
    System.out.println("Capacity: "+ob1.capacity());
    //
    ob1.trimToSize();
    System.out.println("Size: "+ob1.size());
    System.out.println("Capacity: "+ob1.capacity());
    //
    ob1.setSize(6);
    System.out.println("Size: "+ob1.size());
    System.out.println("Capacity: "+ob1.capacity());
    //
    ob1.trimToSize();
    System.out.println("Size: "+ob1.size());
    System.out.println("Capacity: "+ob1.capacity());
    System.out.println("Is Empty: "+ob1.isEmpty());
  }

  public static void main(String[] args) {
    Capacity_SizeManagement ob = new Capacity_SizeManagement();
    ob.methods();
  }
}