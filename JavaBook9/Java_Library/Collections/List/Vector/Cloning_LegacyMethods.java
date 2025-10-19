import java.util.Vector;
import java.util.ListIterator;

public class Cloning_LegacyMethods{
  
  @SuppressWarnings("unchecked")
  public void methods(){
    Vector<Integer> ob1 = new Vector<Integer>();
    ob1.add(10);
    ob1.add(20);
    ob1.add(30);
    ob1.add(40);
    ob1.add(50);
    System.out.println("Integer Items in Vector are: ");
    ListIterator<Integer> ob2 = ob1.listIterator(ob1.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    Vector<Integer> ob3 = (Vector<Integer>) ob1.clone();
    System.out.println("Integer Items in Clone Vector are: ");
    ob2 = ob3.listIterator(ob3.size());
    while(ob2.hasPrevious()){
      System.out.println(ob2.previous());
    }
    //
    System.out.println("ob1 equals ob3: "+ob1.equals(ob3));
    //
    System.out.println("Hash code of ob1: "+ob1.hashCode());
    System.out.println("Hash code of ob3: "+ob3.hashCode());
  }

  public static void main(String[] args){
    Cloning_LegacyMethods ob = new Cloning_LegacyMethods();
    ob.methods();
  }
}