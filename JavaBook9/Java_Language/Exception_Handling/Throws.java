/*
 * If a method is capable of causing an exception that it does not handle, it must specify this
behavior so that callers of the method can guard themselves against that exception. You do
this by including a throws clause in the method’s declaration. A throws clause lists the types
of exceptions that a method might throw. This is necessary for all exceptions, except those
of type Error or RuntimeException, or any of their subclasses. All other exceptions that a
method can throw must be declared in the throws clause. If they are not, a compile-time
error will result.
This is the general form of a method declaration that includes a throws clause:
type method-name(parameter-list) throws exception-list
{
// body of method
}
Here, exception-list is a comma-separated list of the exceptions that a method can throw.
Following is an example of an incorrect program that tries to throw an exception that
it does not catch. Because the program does not specify a throws clause to declare this fact,
the program will not compile.
 */

import java.util.Scanner;

public class Throws{

  @SuppressWarnings("null")
  public void RE()throws ArithmeticException, ArrayIndexOutOfBoundsException, NullPointerException{
    int ch=1;
    System.out.println("Enter 1 for Arithmetic Exception.");
    System.out.println("Enter 2 for ArrayIndexOutOfBoundsException.");
    System.out.println("Enter 3 for NullPointerException.");
    System.out.println("Enter your choice: ");
    Scanner sc = new Scanner(System.in);
    ch = sc.nextInt();
    switch(ch){
      case 1: 
        int a, b, c;
        a = 10;
        b = 0;
        c = a/b;
        System.out.println("a="+a+"\nb="+b+"\nc="+c);
        break;
      case 2:
        int arr[] = {1, 2, 3, 4, 5};
        System.out.println(arr[10]);
        break;
      case 3:
        String s = null;
        System.out.println(s.length());
        break;
      default:
        System.out.println("Invalid Choice!!");
    }
    sc.close();
  }
  
  public static void main(String[] args){
    Throws ob = new Throws();
    ob.RE();
  }
}