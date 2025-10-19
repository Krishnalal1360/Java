import java.util.Vector;
import java.util.ListIterator;

public class Array_Conversion{
  
  public void methods(){
    Vector<Integer> ob1 = new Vector<Integer>();
    ob1.add(10);
    ob1.add(20);
    ob1.add(30);
    ob1.add(40);
    ob1.add(50);
    System.out.println("Integer Items in Vector 1 are: ");
    ListIterator<Integer> ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    Object ar1[] = new Object[ob1.size()];
    ob1.toArray(ar1);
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
    System.out.println("Integer Items in Vector 2 are: ");
    ob2 = ob3.listIterator(ob3.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    Integer ar2[] = new Integer[ob3.size()];
    ob3.toArray(ar2);
    System.out.println("Integer Items in Integer array are: ");
    for(Integer i: ob3){
      System.out.println(i);
    }
  }

  public static void main(String[] args){
    Array_Conversion ob = new Array_Conversion();
    ob.methods();
  }
}
