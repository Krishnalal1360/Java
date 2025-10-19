public class parameterizedConstructor {

  private int a=0;

  parameterizedConstructor(int a){
    System.out.println("Parameterized Constructor called!");
    this.a=a;
  }

  parameterizedConstructor(parameterizedConstructor ob){
    System.out.println("Parameterized Constructor called!");
    this.a = ob.a;
  }

  private void display(){
    System.out.println("a="+a);
  }

  public static void main(String[] args) {
    parameterizedConstructor ob = new parameterizedConstructor(10);
    ob.display();
    parameterizedConstructor ob1 = new parameterizedConstructor(ob);
    ob1.display();
    System.out.println("ob address: "+ob);
    System.out.println("ob1 address: "+ob1);
  }
}