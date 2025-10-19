import java.util.Stack;
import java.util.ListIterator;

public class Capacity_Management_Methods{
  
  public void methods(){
    Stack<Integer> ob1 = new Stack<Integer>();
    System.out.println("Capacity of Stack: "+ob1.capacity());
    System.out.println("Size of Stack: "+ob1.size());
    ob1.push(10);
    ob1.addElement(20);
    ob1.insertElementAt(30, 2);
    ob1.add(40);
    ob1.add(4, 50);
    System.out.println("Integer Items in Stack are: ");
    ListIterator<Integer> ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    System.out.println("Capacity of Stack: "+ob1.capacity());
    System.out.println("Size of Stack: "+ob1.size());
    ob1.push(60);
    ob1.push(70);
    ob1.push(80);
    ob1.push(90);
    ob1.push(100);
    ob1.push(110);
    System.out.println("Integer Items in Stack are: ");
    ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    System.out.println("Capacity of Stack: "+ob1.capacity());
    System.out.println("Size of Stack: "+ob1.size());
    //
    ob1.ensureCapacity(10);
    System.out.println("Integer Items in Stack are: ");
    ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    System.out.println("Capacity of Stack: "+ob1.capacity());
    System.out.println("Size of Stack: "+ob1.size());
    System.out.println("Integer Items in Stack are: ");
    ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    ob1.trimToSize();
    System.out.println("Capacity of Stack: "+ob1.capacity());
    System.out.println("Size of Stack: "+ob1.size());
    System.out.println("Integer Items in Stack are: ");
    ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    ob1.setSize(5);
    ob1.trimToSize();
    System.out.println("Capacity of Stack: "+ob1.capacity());
    System.out.println("Size of Stack: "+ob1.size());
    System.out.println("Integer Items in Stack are: ");
    ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    ob1.setSize(10);
    ob1.trimToSize();
    System.out.println("Capacity of Stack: "+ob1.capacity());
    System.out.println("Size of Stack: "+ob1.size());
    System.out.println("Integer Items in Stack are: ");
    ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    System.out.println("Capacity of Stack: "+ob1.capacity());
    System.out.println("Size of Stack: "+ob1.size());
  }

  public static void main(String[] args){
    Capacity_Management_Methods ob = new Capacity_Management_Methods();
    ob.methods();
  }
}