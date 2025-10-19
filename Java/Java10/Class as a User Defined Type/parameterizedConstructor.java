import java.util.Scanner;
public class parameterizedConstructor{

  static private String n="";
  private int a=0;
  private char g='\u0000';
  private boolean ms=false;
  private float w=0.0f;

  private parameterizedConstructor(String n, int a, char g, boolean ms, float w){
    parameterizedConstructor.n=n;
    this.a=a;
    this.g=g;
    this.ms=ms;
    this.w=w;
  }

  private parameterizedConstructor(){
    /*this.n=n;
    this.a=a;
    this.g=g;
    this.ms=ms;
    this.w=w;*/
  }

  private parameterizedConstructor(String n, int a, char g){
    this(false, 0.0f);
    parameterizedConstructor.n=n;
    this.a=a;
    this.g=g;
  }

  private parameterizedConstructor(boolean ms, float w){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter marital status: ");
    this.ms = sc.nextBoolean();
    System.out.println("Enter weight: ");
    this.w = sc.nextFloat();
    sc.close();
  }

  public static void main(String[] args) {

    parameterizedConstructor ob1 = new parameterizedConstructor();
    System.out.println("\nIdentity of Person 1: ");
    System.out.println("Name: "+n);
    System.out.println("Age: "+ob1.a);
    System.out.println("Gender: "+ob1.g);
    System.out.println("Marital Status: "+ob1.ms);
    System.out.println("Weight: "+ob1.w);

    parameterizedConstructor ob2 = new parameterizedConstructor("Alex Christ", 23, 'M', true, 45.54f);
    System.out.println("\nIdentity of Person 2: ");
    System.out.println("Name: "+n);
    System.out.println("Age: "+ob2.a);
    System.out.println("Gender: "+ob2.g);
    System.out.println("Marital Status: "+ob2.ms);
    System.out.println("Weight: "+ob2.w);

    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter name for Person 3: ");
    String n = sc.nextLine();
    System.out.println("Enter age for Person 3: ");
    int a = sc.nextInt();
    System.out.println("Enter gender for Person 3: ");
    char g = sc.next().charAt(0);
    parameterizedConstructor ob3 = new parameterizedConstructor(n, a, g);
    System.out.println("\nIdentity of Person 3: ");
    System.out.println("Name: "+n);
    System.out.println("Age: "+ob3.a);
    System.out.println("Gender: "+ob3.g);
    System.out.println("Marital Status: "+ob3.ms);
    System.out.println("Weight: "+ob3.w);
    System.out.println();
    System.out.println("Weight of Person 1: "+ob1.w);
    System.out.println("Weight of Person 2: "+ob2.w);
    System.out.println("Weight of Person 3: "+ob3.w);
    System.out.println();
    System.out.println("Name of Person 1: "+n);
    System.out.println("Name of Person 2: "+n);
    System.out.println("Name of Person 3: "+n);
    sc.close();
  }
}