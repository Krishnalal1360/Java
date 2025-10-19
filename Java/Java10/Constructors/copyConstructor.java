public class copyConstructor {

  private int a=0;

  private copyConstructor(){
    System.out.println("Copy constructor is called!");
    this.a = 10;
  }

  private copyConstructor(int a){
    System.out.println("Copy constructor is called!");
    this.a = a;
  }

  private void display(){
    System.out.println("a="+a);
  }
  public static void main(String[] args) {
    copyConstructor ob = new copyConstructor();
    System.out.println("ob address: "+ob);
    ob.display();
    copyConstructor ob1 = ob;
    System.out.println("ob1 address: "+ob1);
    ob1.display();
    copyConstructor ob2 = new copyConstructor(20);
    System.out.println("ob2 address: "+ob2);
    ob2.display();
    copyConstructor ob3 = ob2;
    System.out.println("ob3 address: "+ob3);
    ob3.display();
  }
}
