class abc{

  public int a=100;
  protected int b=200;
  private int c=300;
  private int sum=0;

  private void add(){
    sum = a+b+c;
  }

  public void display(){
    add();
    System.out.println("Value of a: "+a);
    System.out.println("Value of b: "+b);
    System.out.println("Value of c: "+c);
    System.out.println("Value of sum: "+sum);
  }

}

public class xyz extends abc {
  public static void main(String[] args) {
    abc ob1 = new abc();
    System.out.println("ob1.a="+ob1.a);
    System.out.println("ob1.b="+ob1.b);
    //System.out.println("ob1.c="+ob1.c);
    //ob1.add();
    ob1.display();
  }
}
