/*
 * The valueOf( ) method converts data from its internal format into a human-readable form.
It is a static method that is overloaded within String for all of Java’s built-in types so that
each type can be converted properly into a string. valueOf( ) is also overloaded for type Object, 
so an object of any class type you create can also be used as an argument. (Recall that Object is 
a superclass for all classes.)
 */

import java.lang.String;

public class Data_Conversion{
  
  public void booleanString(boolean bool){
    String st = "";
    System.out.println("\nBoolean to String");
    System.out.println("bool="+bool);
    st = String.valueOf(bool);
    System.out.println("st="+st);
  }

  public void byteString(byte b){
    String st = "";
    System.out.println("\nByte to String");
    System.out.println("b="+b);
    st = String.valueOf(b);
    System.out.println("st="+st);
  }

  public void shortString(short s){
    String st = "";
    System.out.println("\nShort to String");
    System.out.println("s="+s);
    st = String.valueOf(s);
    System.out.println("st="+st);
  }

  public void intString(int i){
    String st = "";
    System.out.println("\nInteger to String");
    System.out.println("i="+i);
    st = String.valueOf(i);
    System.out.println("st="+st);
  }

  public void longString(long l){
    String st = "";
    System.out.println("\nLong to String");
    System.out.println("l="+l);
    st = String.valueOf(l);
    System.out.println("st="+st);
  }

  public void floatString(float f){
    String st = "";
    System.out.println("\nFloat to String");
    System.out.println("f="+f);
    st = String.valueOf(f);
    System.out.println("st="+st);
  }

  public void doubleString(double d){
    String st = "";
    System.out.println("\nDouble to String");
    System.out.println("d="+d);
    st = String.valueOf(d);
    System.out.println("st="+st);
  }

  public void charString(char c){
    String st = "";
    System.out.println("\nCharacter to String");
    System.out.println("c="+c);
    st = String.valueOf(c);
    System.out.println("st="+st);
  }
  
  public static void main(String args[]){
    boolean bool = false;
    byte b = 10;  
    short s = 20;
    int i = 30;
    long l = 40;
    float f = 50.0f;
    double d = 60.0;
    char c = 'a';
    Data_Conversion ob = new Data_Conversion();
    ob.booleanString(bool);
    bool = true;
    ob.booleanString(bool);
    ob.byteString(b);
    ob.shortString(s);
    ob.intString(i);
    ob.longString(l);
    ob.floatString(f);
    ob.doubleString(d);
    ob.charString(c);
  }
}