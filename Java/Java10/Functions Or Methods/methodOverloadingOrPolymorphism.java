public class methodOverloadingOrPolymorphism {

  private int calculator(int a, int b){
    System.out.println("a+b="+(a+b));
    System.out.println("a-b="+(a-b));
    System.out.println("a*b="+(a*b));
    System.out.println("a/b="+(a/b));
    return 0;
  }

  private float calculator(float a, float b){
    System.out.println("a+b="+(a+b));
    System.out.println("a-b="+(a-b));
    System.out.println("a*b="+(a*b));
    System.out.println("a/b="+(a/b));
    return 0.0f;
  }

  public static void main(String[] args) {
    int x1, y1;
    float x2, y2;
    methodOverloadingOrPolymorphism ob = new methodOverloadingOrPolymorphism();
    x1 = 100;
    y1 = 10;
    x2 = 100.0f;
    y2 = 10.0f;
    ob.calculator(x1, y1);
    ob.calculator(x2, y2);
  }
}