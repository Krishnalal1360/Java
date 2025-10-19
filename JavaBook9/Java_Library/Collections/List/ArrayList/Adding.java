import java.util.List;
import java.util.ArrayList;

public class Adding{

  public void boolean_add(){
    ArrayList<Boolean> ob = new ArrayList<Boolean>();
    ob.add(true);
    ob.add(false);
    System.out.println("Items in Boolean ArrayList are: ");
    for(Boolean i: ob){
      System.out.println(i);
    }
  }

  public void char_add(){
    ArrayList<Character> ob = new ArrayList<Character>();
    ob.add('A');
    ob.add('a');
    System.out.println("Items in Character ArrayList are: ");
    for(Character i: ob){
      System.out.println(i);
    }
  }

  public void int_add(){
    ArrayList<Integer> ob = new ArrayList<Integer>();
    ob.add(1);
    ob.add(2);
    System.out.println("Items in Integer ArrayList are: ");
    for(Integer i: ob){
      System.out.println(i);
    }
  }

  public void double_add(){
    ArrayList<Double> ob = new ArrayList<Double>();
    ob.add(1.1d);
    ob.add(2.2d);
    System.out.println("Items in Double ArrayList are: ");
    for(Double i: ob){
      System.out.println(i);
    }
  }

  public void string_add(){
    ArrayList<String> ob = new ArrayList<String>();
    ob.add("Java");
    ob.add("C++");
    System.out.println("Items in String ArrayList are: ");
    for(String i: ob){
      System.out.println(i);
    }
    //
    ob.add(0, "Python");
    System.out.println("Items in String ArrayList are: ");
    for(String i: ob){
      System.out.println(i);
    }
    ob.add(1, "C");
    System.out.println("Items in String ArrayList are: ");
    for(String i: ob){
      System.out.println(i);
    }
    ob.add(4, "JavaScript");
    System.out.println("Items in String ArrayList are: ");
    for(String i: ob){
      System.out.println(i);
    }
    //
    try{
      ob.add(6, "Rust");
    }catch(IndexOutOfBoundsException e){
      System.out.println("Index Out Of Bounds Exception Handling");
      System.out.println("Message: "+e.getMessage());
      System.out.println("Cause: "+e.getCause());
      System.out.println("Class: "+e.getClass());
      System.out.println("Trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
    //
    List<String> ob1 = List.of("Ruby", "Rust");
    ob.addAll(ob1);
    System.out.println("Items in String ArrayList are: ");
    for(String i: ob){
      System.out.println(i);
    }
    //
    List<String> ob2 = List.of("Swift", "C#");
    ob.addAll(7, ob2);
    System.out.println("Items in String ArrayList are: ");
    for(String i: ob){
      System.out.println(i);
    }
  }
  
  public static void main(String[] args){
    Adding ob = new Adding();
    ob.boolean_add();
    ob.char_add();
    ob.int_add();
    ob.double_add();
    ob.string_add();
  }
}