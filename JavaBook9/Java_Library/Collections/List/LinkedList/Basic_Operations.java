import java.util.LinkedList;

public class Basic_Operations{

  public void methods(){
    LinkedList<Integer> ob1 = new LinkedList<Integer>();
    ob1.add(10);
    ob1.add(20);
    ob1.add(30);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    ob1.add(3, 40);
    ob1.add(4, 50);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    System.out.println("Element at index 0: "+ob1.get(0));
    System.out.println("Element at last index: "+ob1.get(ob1.size()-1));
    //
    ob1.set(0, 100);
    ob1.set(1, 200);
    ob1.set(2, 300);
    ob1.set(3, 400);
    ob1.set(4, 500);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    ob1.add(400);
    ob1.add(300);
    ob1.add(200);
    ob1.add(100);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    ob1.remove(4);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    ob1.remove((Integer)100);
    ob1.remove((Integer)200);
    ob1.remove((Integer)300);
    ob1.remove((Integer)400);
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    System.out.println("Size: "+ob1.size());
    //
    System.out.println("Is Empty: "+ob1.isEmpty());
    //
    System.out.println("ob1 contains 100: "+ob1.contains(100));
    System.out.println("ob1 contains 200: "+ob1.contains(200));
    System.out.println("ob1 contains 300: "+ob1.contains(300));
    System.out.println("ob1 contains 400: "+ob1.contains(400));
    System.out.println("ob1 contains 500: "+ob1.contains(500));
    //
    ob1.clear();
    System.out.println("Size: "+ob1.size());
    System.out.println("Is Empty: "+ob1.isEmpty());
    System.out.println("Integer Items in LinkedList are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Basic_Operations ob = new Basic_Operations();
    ob.methods();
  }
}