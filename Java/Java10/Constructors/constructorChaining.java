public class constructorChaining {
  private int a=0;

  private constructorChaining(){
    this(10);
    System.out.println("Default Constructor");
  }

  private constructorChaining(int a){
    //this();
    System.out.println("Parameterized Constructor");
    this.a = a;
  }

  private void display(){
    System.out.println("a="+a);
  }
  public static void main(String[] args) {
    constructorChaining ob = new constructorChaining();
    System.out.println("ob address: "+ob);
    ob.display();
  }
}