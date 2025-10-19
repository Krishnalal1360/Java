import java.util.Stack;
import java.util.ListIterator;

public class Object_Methods_And_Utilities{
  
  @SuppressWarnings("unchecked")
  public void methods(){
    Stack<Integer> ob1 = new Stack<Integer>();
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
    System.out.println("Capacity: "+ob1.capacity());
    System.out.println("Size: "+ob1.size());
    //
    Stack<Integer> ob3 = (Stack<Integer>) ob1.clone();
    ob2 = ob3.listIterator(ob3.size());
    System.out.println("Integer Items in Clone Stack are: ");
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    System.out.println("Capacity: "+ob3.capacity());
    System.out.println("Size: "+ob3.size());
    //
    System.out.println("Is ob1 equals to ob3: "+ob1.equals(ob3));
    Stack<Integer> ob4 = new Stack<Integer>();
    ob4.push(10);
    ob4.push(20);
    ob4.push(30);
    System.out.println("Capacity: "+ob4.capacity());
    System.out.println("Size: "+ob4.size());
    System.out.println("Integer Items in Stack are: ");
    ob2 = ob4.listIterator(ob4.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    System.out.println("Is ob1 equals to ob4: "+ob1.equals(ob4));
    //
    System.out.println("ob1 hash code: "+ob1.hashCode());
    System.out.println("ob3 hash code: "+ob3.hashCode());
    System.out.println("ob4 hash code: "+ob4.hashCode());
  }

  public static void main(String[] args){
    Object_Methods_And_Utilities ob = new Object_Methods_And_Utilities();
    ob.methods();
  }
}