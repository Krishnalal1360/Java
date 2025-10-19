class sum{

  public int a, b, c;

  public void add(){
    getValue();
    c = a+b;
  }

  private void getValue(){
    a = 100;
    b = 200;
  }

  public void display(){
    System.out.println("\nValue of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of c: "+c);
  }

}

public class abc{
  public static void main(String[] args) {
    sum ob1 = new sum();
    ob1.a = 10;
    ob1.b = 20;
    ob1.add();
    ob1.display();
    //ob1.getValue();
  }
}