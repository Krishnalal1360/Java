import java.lang.Enum;

@SuppressWarnings("unused")
enum Fruit{

  Apple(100), Mango(200), Pineapple(300), Strawberry(400), Blueberry(500);

  private int price;

  Fruit(int price){
    this.price = price;
  }

  public int get_price(){
    return this.price;
  }

  public void set_price(int price){
    this.price = price;
  }
}

public class Enum2{

  public static void main(String[] args){
    Fruit fruit[] = Fruit.values();
    System.out.println("Items and Price List: ");
    for(Fruit f: fruit){
      System.out.println(f.ordinal()+" "+f.name()+": Price-"+f.get_price());
    }
    //
    Fruit f1 = Fruit.valueOf("Apple");
    f1.set_price(1000);
    f1 = Fruit.valueOf("Mango");
    f1.set_price(2000);
    f1 = Fruit.valueOf("Pineapple");
    f1.set_price(3000);
    f1 = Fruit.valueOf("Strawberry");
    f1.set_price(4000);
    f1 = Fruit.valueOf("Blueberry");
    f1.set_price(5000);
    //
    System.out.println("Items and Price List: ");
    for(Fruit f: fruit){
      System.out.println(f.ordinal()+" "+f.name()+": Price-"+f.get_price());
    }
    //
    f1 = Fruit.valueOf("Apple");
    Fruit f2 = Fruit.valueOf("Mango");
    if(f1.compareTo(f2) < 0){
      System.out.println("f1 is at lower index than f2");
    }
    if(f1.compareTo(f1) == 0){
      System.out.println("Both f1 are at same index");
    }
    if(f2.compareTo(f1) > 0){
      System.out.println("f2 is at higher index than f1");
    }
    //
    if(f1.equals(f1)){
      System.out.println("f1 and f1 are equal");
    }else{
      System.out.println("f1 and f1 are not equal");
    }
    if(f1.equals(f2)){
      System.out.println("f1 and f2 are equal");
    }else{
      System.out.println("f1 and f2 are not equal");
    }
    //
    if(f1 == f2){
      System.out.println("f1 and f2 are strictly equal");
    }else{
      System.out.println("f1 and f2 are not strictly equal");
    }
  }
}