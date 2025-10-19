/*
 * StringBuffer defines these four constructors:
StringBuffer( )
StringBuffer(int size)
StringBuffer(String str)
StringBuffer(CharSequence chars)
The default constructor (the one with no parameters) reserves room for 16 characters
without reallocation. The second version accepts an integer argument that explicitly sets
the size of the buffer. The third version accepts a String argument that sets the initial
contents of the StringBuffer object and reserves room for 16 more characters without
reallocation. StringBuffer allocates room for 16 additional characters when no specific
buffer length is requested, because reallocation is a costly process in terms of time. Also,
frequent reallocations can fragment memory. By allocating room for a few extra characters,
StringBuffer reduces the number of reallocations that take place. The fourth constructor
creates an object that contains the character sequence contained in chars and reserves room
for 16 more characters.
 */

 import java.lang.String;
 import java.lang.StringBuffer;

public class StringBuffer_Constructors{

  public StringBuffer sb;
  
  public StringBuffer_Constructors(){
    this.sb = new StringBuffer();
  }

  public StringBuffer_Constructors(int size){
    this.sb = new StringBuffer(size);
  }

  public StringBuffer_Constructors(String st){
    this.sb = new StringBuffer(st);
  }

  public StringBuffer_Constructors(CharSequence chars){
    this.sb = new StringBuffer(chars);
  }

  public static void main(String[] args){
    String st = "Java";
    CharSequence cs= "Python";
    StringBuffer_Constructors ob = new StringBuffer_Constructors();
    System.out.println("ob.sb="+ob.sb);
    System.out.println("ob.sb.length="+ob.sb.length());
    System.out.println("ob.sb.capacity="+ob.sb.capacity());
    System.out.println();
    StringBuffer_Constructors ob1 = new StringBuffer_Constructors(10);
    System.out.println("ob1.sb="+ob1.sb);
    System.out.println("ob1.sb.length="+ob1.sb.length());
    System.out.println("ob1.sb.capacity="+ob1.sb.capacity());
    System.out.println();
    StringBuffer_Constructors ob2 = new StringBuffer_Constructors(st);
    System.out.println("ob2.sb="+ob2.sb);
    System.out.println("ob2.sb.length="+ob2.sb.length());
    System.out.println("ob2.sb.capacity="+ob2.sb.capacity());
    System.out.println();
    StringBuffer_Constructors ob3 = new StringBuffer_Constructors(cs);
    System.out.println("ob3.sb="+ob3.sb);
    System.out.println("ob3.sb="+ob3.sb.length());
    System.out.println("ob3.sb="+ob3.sb.capacity());
    System.out.println();
  }
}
