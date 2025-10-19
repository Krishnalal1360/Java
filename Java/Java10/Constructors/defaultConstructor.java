public class defaultConstructor{

  static private int a=0;
  defaultConstructor(){
    a = a+1;
    System.out.println("a="+a);
  }
  public static void main(String[] args) {
    System.out.println("a="+a);
    defaultConstructor ob = new defaultConstructor();
    System.out.println("a="+a);
    System.out.println("ob address: "+ob);
  }
}