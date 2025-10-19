/*
 * Even though Java’s char type uses 16 bits to represent the basic Unicode character set,
the typical format for strings on the Internet uses arrays of 8-bit bytes constructed from the
ASCII character set. Because 8-bit ASCII strings are common, the String class provides
constructors that initialize a string when given a byte array.
 */
import java.lang.String;


public class String_Constructors{
  
  public String st;

  public String_Constructors(){
    this.st = "";
  }

  public String_Constructors(char ar[]){
    this.st = new String(ar);
  }

  public String_Constructors(char ar[], int startIndex, int numberOfChars){
    this.st = new String(ar, startIndex, numberOfChars);
  }

  public String_Constructors(String st){
    this.st = new String(st);
  }

  public String_Constructors(byte arr[]){
    this.st = new String(arr);
  }

  public String_Constructors(byte arr[], int startIndex, int numberOfChars){
    this.st = new String(arr, startIndex, numberOfChars);
  }

  public static void main(String[] args){
    char ar[] = {'S', 't', 'r', 'i', 'n', 'g'};
    String st = "Java";
    byte arr[] = {65, 66, 67, 68, 69, 70};
    String_Constructors ob = new String_Constructors();
    System.out.println("ob.st="+ob.st);
    String_Constructors ob1 = new String_Constructors(ar);
    System.out.println("ob1.st="+ob1.st);
    String_Constructors ob2 = new String_Constructors(ar, 2, 4);
    System.out.println("ob2.st="+ob2.st);
    String_Constructors ob3 = new String_Constructors(st);
    System.out.println("ob3.st="+ob3.st);
    ar[0] = 'B';
    ar[1] = 'o';
    for(char i: ar){
      System.out.print(i+" ");
    }
    System.out.println();
    System.out.println("ob1.st="+ob1.st);
    System.out.println("ob2.st="+ob2.st);
    String_Constructors ob4 = new String_Constructors(arr);
    System.out.println("ob4.st="+ob4.st);
    String_Constructors ob5 = new String_Constructors(arr, 0, 4);
    System.out.println("ob5.st="+ob5.st);
    arr[0] = 97;
    arr[1] = 98;
    arr[2] = 99;
    arr[3] = 100;
    arr[4] = 101;
    arr[5] = 102;
    for(int i=0;i<arr.length;i++){
      System.out.print(arr[i]+" ");
    }
    System.out.println();
    System.out.println("ob4.st="+ob4.st);
    System.out.println("ob5.st="+ob5.st);
  }
}
