//Inherited via Vector
import java.util.Stack;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Enumeration;
import java.util.List;

public class List_Interface_Methods{

  public void add_elements(){
    Stack<Integer> ob1 = new Stack<Integer>();
    ob1.add(10);
    ob1.add(1, 20);
    //
    Stack<Integer> ob2 = new Stack<Integer>();
    ob2.add(30);
    ob2.add(1, 40);
    ob1.addAll(ob2);
    //
    Stack<Integer> ob3 = new Stack<Integer>();
    ob3.add(50);
    ob3.add(1, 60);
    ob1.addAll(0, ob3);
    //
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
  }

  public void access_elements(){
    Stack<Integer> ob1 = new Stack<Integer>();
    ob1.add(10);
    ob1.add(1, 20);
    //
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    //
    System.out.println("Get Element at index: "+ob1.get(0));
    System.out.println("Get Element at index: "+ob1.get(1));
    //System.out.println("Get Element at index: "+ob1.get(2)); IndexOutOfBoundsException
    //
    ob1.set(0, 100);
    ob1.set(1, 200);
    //ob1.set(2, 300); IndexOutOfBoundsException
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    //
    System.out.println("ob1 contains 100: "+ob1.contains(100));
    System.out.println("ob1 contains 200: "+ob1.contains(200));
    System.out.println("ob1 contains 300: "+ob1.contains(300));
    //
    System.out.println("Index of 100 in ob1 is: "+ob1.indexOf(100));
    System.out.println("Index of 200 in ob1 is: "+ob1.indexOf(200));
    System.out.println("Index of 300 in ob1 is: "+ob1.indexOf(300));
    //
    ob1.add(200);
    ob1.add(100);
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Index of 100 from last in ob1 is: "+ob1.lastIndexOf(100));
    System.out.println("Index of 200 from last in ob1 is: "+ob1.lastIndexOf(200));
    System.out.println("Index of 300 from last in ob1 is: "+ob1.lastIndexOf(300));
  }

  public void remove_elements(){
    Stack<Integer> ob1 = new Stack<Integer>();
    ob1.add(10);
    ob1.add(1, 20);
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Element at index 0 is removed: "+ob1.remove(0));
    System.out.println("Element at index 1 is removed: "+ob1.remove(0));
    //System.out.println("Element at index 2 is removed: "+ob1.remove(0)); ArrayIndexOutOfBoundsException
    //
    ob1.add(10);
    ob1.add(1, 20);
    ob1.add(20);
    ob1.add(3, 10);
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Element 10 is removed: "+ob1.remove((Integer)10));
    System.out.println("Element 20 is removed: "+ob1.remove((Integer)20));
    System.out.println("Element 30 is removed: "+ob1.remove((Integer)30));
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Element 10 is removed: "+ob1.remove((Integer)10));
    System.out.println("Element 20 is removed: "+ob1.remove((Integer)20));
    System.out.println("Element 30 is removed: "+ob1.remove((Integer)30));
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Element 10 is removed: "+ob1.remove((Integer)10));
    System.out.println("Element 20 is removed: "+ob1.remove((Integer)20));
    System.out.println("Element 30 is removed: "+ob1.remove((Integer)30));
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    //
    ob1.add(10);
    ob1.add(20);
    ob1.add(30);
    System.out.println("Integer Items in Stack 1 are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    Stack<Integer> ob2 = new Stack<Integer>();
    ob2.add(30);
    ob2.add(40);
    ob2.add(50);
    System.out.println("Integer Items in Stack 2 are: ");
    for(int i: ob2){
      System.out.println(i);
    }
    ob1.removeAll(ob2);
    System.out.println("Integer Items in Stack 1 are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Integer Items in Stack 2 are: ");
    for(int i: ob2){
      System.out.println(i);
    }
    //
    ob1.add(30);
    System.out.println("Integer Items in Stack 1 are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Integer Items in Stack 2 are: ");
    for(int i: ob2){
      System.out.println(i);
    }
    ob1.retainAll(ob2);
    System.out.println("Integer Items in Stack 1 are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Integer Items in Stack 2 are: ");
    for(int i: ob2){
      System.out.println(i);
    }
    //
    ob1.add(0, 20);
    ob1.add(0, 10);
    System.out.println("Integer Items in Stack 1 are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Integer Items in Stack 2 are: ");
    for(int i: ob2){
      System.out.println(i);
    }
    ob1.clear();
    ob2.clear();
    System.out.println("Integer Items in Stack 1 are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Integer Items in Stack 2 are: ");
    for(int i: ob2){
      System.out.println(i);
    }
  }

  public void element_iteration(){
    System.out.println("\nStack LIFO");
    Stack<Integer> ob1 = new Stack<Integer>();
    ob1.push(10);
    ob1.push(20);
    ob1.push(30);
    ob1.push(40);
    ob1.push(50);
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Peek Item: "+ob1.peek());
    System.out.println("Iterating Stack LIFO based is: ");
    Iterator<Integer> ob = ob1.iterator();
    while(ob.hasNext()){
      System.out.println(ob.next());
    }
    //
    ListIterator<Integer> ob2 = ob1.listIterator();
    System.out.println("Iterating Stack LIFO based from bottom to top is: ");
    while(ob2.hasNext()){
      System.out.println(ob2.next());
    }
    //
    ListIterator<Integer> ob3 = ob1.listIterator(ob1.size());
    System.out.println("Iterating Stack LIFO based from top to bottom is: ");
    while(ob3.hasPrevious()){
      System.out.println(ob3.previous());
    }
    //
    Stack<Integer> ob4 = new Stack<Integer>();
    ob4.add(10);
    ob4.add(20);
    ob4.add(30);
    Enumeration<Integer> ob5 = ob4.elements();
    System.out.println("Iterating Stack using Enumeration: ");
    while(ob5.hasMoreElements()){
      System.out.println(ob5.nextElement());
    }
  }

  public void size_state(){
    Stack<Integer> ob1 = new Stack<Integer>();
    System.out.println("Size of Stack: "+ob1.size());
    System.out.println("Is Stack empty: "+ob1.isEmpty());
    ob1.add(10);
    ob1.add(20);
    ob1.add(30);
    System.out.println("Size of Stack: "+ob1.size());
    System.out.println("Is Stack empty: "+ob1.isEmpty());
  }

  public void bulk_operations(){
    Stack<Integer> ob1 = new Stack<Integer>();
    ob1.push(10);
    ob1.push(20);
    ob1.push(30);
    Stack<Integer> ob2 = new Stack<Integer>();
    ob2.add(30);
    ob2.add(40);
    ob2.add(50);
    ListIterator<Integer> ob3 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Stack 1 are: ");
    while(ob3.hasPrevious()){
      System.out.println(ob3.previous());
    }
    System.out.println("Integer Items in Stack 2 are: ");
    ob3 = ob2.listIterator(ob2.size());
    while(ob3.hasPrevious()){
      System.out.println(ob3.previous());
    }
    System.out.println("Stack 1 contains Stack 2: "+ob1.containsAll(ob2));
    ob2.remove((Integer)30);
    ob2.pop();
    ob2.pop();
    ob2.add(10);
    ob2.add(20);
    System.out.println("Integer Items in Stack 1 are: ");
    ob3 = ob1.listIterator(ob1.size());
    while(ob3.hasPrevious()){
      System.out.println(ob3.previous());
    }
    System.out.println("Integer Items in Stack 2 are: ");
    ob3 = ob2.listIterator(ob2.size());
    while(ob3.hasPrevious()){
      System.out.println(ob3.previous());
    }
    System.out.println("Stack 1 contains Stack 2: "+ob1.containsAll(ob2));
    //
    ob1.push(40);
    ob1.push(50);
    ob1.push(60);
    System.out.println("Integer Items in Stack 1 are: ");
    ob3 = ob1.listIterator(ob1.size());
    while(ob3.hasPrevious()){
      System.out.println(ob3.previous());
    }
    List<Integer> ob4 = ob1.subList(0, ob1.size()-2);
    System.out.println("SubList items are: ");
    ob3 = ob4.listIterator(ob4.size());
    while(ob3.hasPrevious()){
      System.out.println(ob3.previous());
    }
  }

  public void array_conversion(){
    Stack<Integer> ob1 = new Stack<Integer>();
    ob1.push(10);
    ob1.add(20);
    ob1.add(2, 30);
    ListIterator<Integer> ob2 = ob1.listIterator(ob1.size());
    System.out.println("Integer Items in Stack are: ");
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    Object ar1[] = new Object[ob1.size()];
    ob1.toArray(ar1);
    ob2 = ob1.listIterator(ob1.size());
    System.out.println("Items in Object array are: ");
    for(Object i: ar1){
      System.out.println(i);
    }
    Integer ar2[] = new Integer[ob1.size()];
    ob1.toArray(ar2);
    System.out.println("Items in Integer array are: ");
    for(Integer i: ar2){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    List_Interface_Methods ob = new List_Interface_Methods();
    ob.add_elements();
    ob.access_elements();
    ob.remove_elements();
    ob.element_iteration(); 
    ob.size_state();
    ob.bulk_operations();
    ob.array_conversion();
  }
}