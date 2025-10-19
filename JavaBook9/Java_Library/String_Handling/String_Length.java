/*
 * When Java converts data into its string representation during concatenation, it does so by
calling one of the overloaded versions of the string conversion method valueOf( ) defined
by String. valueOf( ) is overloaded for all the primitive types and for type Object. For the
primitive types, valueOf( ) returns a string that contains the human-readable equivalent
of the value with which it is called. For objects, valueOf( ) calls the toString( ) method on the
object.
 */
import java.lang.String;


public class String_Length{
  
  public String st;

  public String_Length(String st){
    this.st = st;
  }

  public void length(){
    System.out.println("Length="+this.st.length());
  }

  public String toString(){
    return this.st;
  }

  public void concat(String st1){
    this.st = this.st.concat(st1);
    //st = st+st1;
    System.out.println("st="+st);
  }

  public static void main(String[] args){
    String st = "Java";
    String_Length ob = new String_Length(st);
    System.out.println("st="+ob.st);
    ob.length();
    String st1 = "String "+st;
    System.out.println("st1="+st1);
    st = "Spring";
    st1 = "Boot";
    String_Length ob1 = new String_Length(st);
    ob1.concat(st1);
  }
}
