
import java.lang.Enum;

@SuppressWarnings("unused")
enum Code{ Java, Python, C, JavaScript, Swift, Kotlin, Rust;
}

public class Enum1{

  public static void main(String[] args){
    Code code = Code.Java;
    System.out.println("code: "+code);
    //
    System.out.println("You have chosen: ");
    switch(code){
      case Java:
        System.out.println("Java");
        break;
      case Python:
        System.out.println("Python");
        break;
      case C:
        System.out.println("C");
        break;
      case JavaScript:
        System.out.println("JavaScript");
        break;
      case Swift:
        System.out.println("Swift");
        break;
      case Kotlin:
        System.out.println("Kotlin");
        break;
      case Rust:
        System.out.println("Rust");
        break;
    }
    //
    Code ar[] = Code.values();
    System.out.println("Elements in Code enum are: ");
    for(int i=0;i<ar.length;i++){
      System.out.println(ar[i]);
    }
    //
    Code c1 = Code.valueOf("Java");
    System.out.println("c1: "+c1);
    Code c2 = Code.valueOf("Rust");
    System.out.println("c2: "+c2);
    //
    System.out.println("Elements in Code enum are: ");
    for(Code c3: ar){
      System.out.println(c3.ordinal()+" "+c3.name());
    }
    //
    System.out.println("Elements in Code enum are: ");
    for(Code c4: Code.values()){
      System.out.println(c4);
    }
  }
}