public class constructorOverloading {

  private int a=10;

  private constructorOverloading(){
    System.out.println("Default Constructor");
  }

  private constructorOverloading(int a){
    System.out.println("Parameterized Constructor");
    this.a = a;
  }

  private constructorOverloading(constructorOverloading ob, constructorOverloading ob1){
    System.out.println("Parameterized Constructor");
    this.a = ob.a+ob1.a;
  }
  private void display(){
    System.out.println("a="+a);
  }

  public static void main(String[] args) {
    constructorOverloading ob = new constructorOverloading();
    ob.display();
    constructorOverloading ob1 = new constructorOverloading(20);
    ob1.display();
    constructorOverloading ob2 = new constructorOverloading(ob, ob1);
    ob2.display();  
    System.out.println("ob address: "+ob);
    System.out.println("ob1 address: "+ob1);
    System.out.println("ob2 address: "+ob2);
  }
}