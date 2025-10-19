import java.util.Stack;

public class Stack_Specific_Methods{

  public void push(){
    System.out.println("\nPush");
    Stack<Integer> ob1 = new Stack<Integer>();
    ob1.push(10);
    ob1.push(20);
    ob1.push(30);
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    //
    Stack<Double> ob2 = new Stack<Double>();  
    ob2.push(10.10d);
    ob2.push(20.20d);
    ob2.push(30.30d);
    System.out.println("Double Items in Stack are: ");
    for(Double i: ob2){
      System.out.println(i);
    }
    //
    Stack<Character> ob3 = new Stack<Character>();
    ob3.push('A');
    ob3.push('B');
    ob3.push('C');
    System.out.println("Character Items in Stack are: ");
    for(Character i: ob3){
      System.out.println(i);
    }
    //
    Stack<String> ob4 = new Stack<String>();
    ob4.push("Java");
    ob4.push("Python");
    ob4.push("C++");
    System.out.println("String Items in Stack are: ");
    for(String i: ob4){
      System.out.println(i);
    }
    //
    Stack<Boolean> ob5 = new Stack<Boolean>();
    ob5.push(true);
    ob5.push(false);
    System.out.println("Boolean Items in Stack are: ");
    for(Boolean i: ob5){
      System.out.println(i);
    }
  }

  public void pop(){
    System.out.println("\nPop");
    Stack<Integer> ob1 = new Stack<Integer>();
    ob1.push(10);
    ob1.push(20);
    ob1.push(30);
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Popped Item is: "+ob1.pop());
    System.out.println("Popped Item is: "+ob1.pop());
    System.out.println("Popped Item is: "+ob1.pop());
    try{
      System.out.println("Popped Item is: "+ob1.pop());
    }catch(Exception e){
      System.out.println("Exception: "+e);
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());
    }
  }

  public void peek(){
    System.out.println("\nPeek");
    Stack<Integer> ob1 = new Stack<Integer>();
    ob1.push(10);
    ob1.push(20);
    ob1.push(30);
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Peeked Item is: "+ob1.peek());
    System.out.println("Popped Item is: "+ob1.pop());
    System.out.println("Peeked Item is: "+ob1.peek());
    System.out.println("Popped Item is: "+ob1.pop());
    System.out.println("Peeked Item is: "+ob1.peek());
    System.out.println("Popped Item is: "+ob1.pop());
    try{
      System.out.println("Peeked Item is: "+ob1.peek());
    }catch(Exception e){
      System.out.println("Exception: "+e);
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Stack Trace: "+e.getStackTrace());
    }
  }

  public void isEmpty(){
    System.out.println("\nIsEmpty");
    Stack<Integer> ob1 = new Stack<Integer>();
    ob1.push(10);
    ob1.push(20);
    ob1.push(30);
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Is Stack Empty: "+ob1.isEmpty());
    System.out.println("Popped Item is: "+ob1.pop());
    System.out.println("Is Stack Empty: "+ob1.isEmpty());
    System.out.println("Popped Item is: "+ob1.pop());
    System.out.println("Is Stack Empty: "+ob1.isEmpty());
    System.out.println("Popped Item is: "+ob1.pop());
    System.out.println("Is Stack Empty: "+ob1.isEmpty());
  }

  public void search(){
    System.out.println("\nSearch");
    Stack<Integer> ob1 = new Stack<Integer>();
    ob1.push(10);
    ob1.push(20);
    ob1.push(30);
    System.out.println("Integer Items in Stack are: ");
    for(int i: ob1){
      System.out.println(i);
    }
    System.out.println("Is 10 in Stack: "+ob1.search(10));
    System.out.println("Is 20 in Stack: "+ob1.search(20));
    System.out.println("Is 30 in Stack: "+ob1.search(30));
    System.out.println("Is 40 in Stack: "+ob1.search(40));
  }

  public static void main(String args[]){
    Stack_Specific_Methods ob = new Stack_Specific_Methods();
    ob.push();  
    ob.pop();
    ob.peek();
    ob.isEmpty();
    ob.search();
  }
}