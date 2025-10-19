class add{

  public int a, b;

  public void Number(int a, int b){
    this.a = a;
    this.b = b;
  }

  public void Object(add ob1, add ob2){
    this.a = ob1.a+ob2.a;
    this.b = ob1.b+ob2.b;
    System.out.println("Sum of "+ob1.a+" and "+ob2.a+" is "+this.a);
    System.out.println("Sum of "+ob1.b+" and "+ob2.b+" is "+this.b);
  }

}

public class add_2_objectsNumbers {
  public static void main(String[] args) {
    add ob1 = new add();
    ob1.Number(100, 50);
    add ob2 = new add();
    ob2.Number(200, 100);
    add ob3 = new add();
    ob3.Object(ob1, ob2);
  }
}