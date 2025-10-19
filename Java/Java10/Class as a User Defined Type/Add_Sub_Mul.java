class Add{
  public int a, b;
  class Sub{
    public int a, b;
    public void sub(int a, int b){
      this.a = a;
      this.b = b;
      System.out.println("Subtraction of "+a+" and "+b+" is "+(a-b));
    }
    class Mul{
      public int a, b;
      public void mul(int a, int b){
        this.a = a;
        this.b = b;
        System.out.println("Multiplication of "+a+" and "+b+" is "+(a*b));
      }
    }
    Mul ob5 = new Mul();
  }
  Sub ob3 = new Sub();
  public void add(int a, int b){
    this.a = a;
    this.b = b;
    System.out.println("Sum of "+a+" and "+b+" is "+(a+b));
  }
}

public class Add_Sub_Mul {
  public static void main(String[] args) {
    Add ob1 = new Add();
    ob1.add(10, 5);

    Add.Sub ob2 = ob1.new Sub();
    ob2.sub(10, 5);

    Add ob4 = new Add();
    ob4.ob3.sub(10, 5);

    ob4.ob3.ob5.mul(10, 5);

    Add.Sub.Mul ob6 = ob2.new Mul();
    ob6.mul(10,5);
  }
}