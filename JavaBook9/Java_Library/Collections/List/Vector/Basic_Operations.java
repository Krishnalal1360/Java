import java.util.Vector;

public class Basic_Operations{

  public void methods(){
    Vector<Integer> ob1 = new Vector<Integer>();
    ob1.add(10);
    System.out.println("Integer Items in Vector are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    ob1.add(1, 20);
    System.out.println("Integer Items in Vector are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    System.out.println("Element at index 0: "+ob1.get(0));
    //
    ob1.set(0, 100);
    ob1.set(1, 200);
    System.out.println("Integer Items in Vector are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    ob1.add(300);
    ob1.add(200);
    ob1.add(100);
    System.out.println("Integer Items in Vector are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    System.out.println("Removing element at index 2: "+ob1.remove(2));
    //
    ob1.remove((Integer)200);
    System.out.println("Integer Items in Vector are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    ob1.remove((Integer)100);
    System.out.println("Integer Items in Vector are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
    //
    System.out.println("Size of Vector: "+ob1.size());
    //
    System.out.println("Is Vector Empty: "+ob1.isEmpty());
    //
    System.out.println("ob1 contains 100: "+ob1.contains(100));
    System.out.println("ob1 contains 200: "+ob1.contains(200));
    System.out.println("ob1 contains 300: "+ob1.contains(300));
    //
    ob1.clear();
    System.out.println("Integer Items in Vector are: ");
    for(Integer i: ob1){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Basic_Operations ob = new Basic_Operations(); 
    ob.methods();
  }
}