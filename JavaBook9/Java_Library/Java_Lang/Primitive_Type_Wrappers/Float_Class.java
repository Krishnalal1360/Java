import java.lang.Float;

public class Float_Class{
  
  public void constants(){
    System.out.println("\nConstants");
    System.out.println(Float.MAX_VALUE);
    System.out.println(Float.MIN_VALUE);
    System.out.println(Float.MIN_NORMAL);
    System.out.println(Float.NEGATIVE_INFINITY);
    System.out.println(Float.POSITIVE_INFINITY);
    System.out.println(Float.NaN);
    System.out.println(Float.MAX_EXPONENT);
    System.out.println(Float.MIN_EXPONENT);
    System.out.println(Float.SIZE);
    System.out.println(Float.BYTES);
    System.out.println(Float.TYPE);
  }

  public void constructors(){
    System.out.println("\nConstructors");
    Float ob = Float.valueOf("10");
    System.out.println("ob value: "+ob.floatValue());
    ob = Float.valueOf(10);
    System.out.println("ob value: "+ob.floatValue());
    ob = Float.valueOf((float)10.5);
    System.out.println("ob value: "+ob.floatValue());
    ob = Float.valueOf('A');
    System.out.println("ob value: "+ob.floatValue());
  }

  public void static_methods(){
    System.out.println("\nStatic Methods");
    Float ob1 = Float.valueOf("10.5");
    Float ob2 = Float.valueOf("-10.5");
    System.out.println("ob1 value: "+ob1.floatValue());
    System.out.println("ob2 value: "+ob2.floatValue());
    System.out.println("ob1 compare ob2: "+Float.compare(ob1, ob2));
    System.out.println("ob2 compare ob1: "+Float.compare(ob2, ob1));
    System.out.println("ob1 compare ob1: "+Float.compare(ob1, ob1));
    System.out.println("ob2 compare ob2: "+Float.compare(ob2, ob2));
    //
    System.out.println("Float to int bits for ob1: "+Float.floatToIntBits(ob1));
    System.out.println("Float to int bits for ob2: "+Float.floatToIntBits(ob2));
    //
    System.out.println("Float to raw int bits for ob1: "+Float.floatToRawIntBits(ob1));
    System.out.println("Float to raw int bits for ob2: "+Float.floatToRawIntBits(ob2));
    //
    System.out.println("Int bits to float for 10: "+Float.intBitsToFloat(10));
    System.out.println("Int bits to float for -10: "+Float.intBitsToFloat(-10));
    //
    System.out.println("Is ob1 finite: "+Float.isFinite(ob1));
    System.out.println("Is ob2 finite: "+Float.isFinite(ob2));
    //
    System.out.println("Is ob1 infinite: "+Float.isInfinite(ob1));
    System.out.println("Is ob2 infinite: "+Float.isInfinite(ob2));
    //
    System.out.println("Is ob1 NaN: "+Float.isNaN(ob1));
    System.out.println("Is ob2 NaN: "+Float.isNaN(ob2));
    //
    System.out.println("Max of ob1 and ob2: "+Float.max(ob1, ob2));
    //
    System.out.println("Min of ob1 and ob2: "+Float.min(ob1, ob2));
    //
    System.out.println("Sum of ob1 and ob2: "+Float.sum(ob1, ob2));
    //
    System.out.println("Parse \"10.5\" into float: "+Float.parseFloat("10.5"));
    System.out.println("Parse \"-10.5\" into float: "+Float.parseFloat("-10.5"));
    //
    System.out.println("ob1 to string: "+Float.toString(ob1));
    System.out.println("ob2 to string: "+Float.toString(ob2));
  }

  public void instance_methods(){
    System.out.println("\nInstance Methods");
    Float ob1 = Float.valueOf("10.5");
    Float ob2 = Float.valueOf("-10.5");
    System.out.println("ob1 value: "+ob1.floatValue());
    System.out.println("ob2 value: "+ob2.floatValue());
    //
    System.out.println("ob1 in byte format: "+ob1.byteValue());
    System.out.println("ob2 in byte format: "+ob2.byteValue());
    //
    System.out.println("ob1 in short format: "+ob1.shortValue());
    System.out.println("ob2 in short format: "+ob2.shortValue());
    //
    System.out.println("ob1 in int format: "+ob1.intValue());
    System.out.println("ob2 in int format: "+ob2.intValue());
    //
    System.out.println("ob1 in long format: "+ob1.longValue());
    System.out.println("ob2 in long format: "+ob2.longValue());
    //
    System.out.println("ob1 in double format: "+ob1.doubleValue());
    System.out.println("ob2 in double format: "+ob2.doubleValue());
    //
    System.out.println("ob1 compare to ob2: "+ob1.compareTo(ob2));
    System.out.println("ob2 compare to ob1: "+ob2.compareTo(ob1));
    System.out.println("ob1 compare to ob1: "+ob1.compareTo(ob1));
    System.out.println("ob2 compare to ob2: "+ob2.compareTo(ob2));
    //
    System.out.println("ob1 hashcode: "+ob1.hashCode());
    System.out.println("ob2 hashcode: "+ob2.hashCode());
    //
    System.out.println("Is ob1 infinite: "+ob1.isInfinite());
    System.out.println("Is ob2 infinite: "+ob2.isInfinite());
    //
    System.out.println("Is ob1 NaN: "+ob1.isNaN());
    System.out.println("Is ob2 NaN: "+ob2.isNaN());
    //
    System.out.println("ob1 to string: "+ob1.toString());
    System.out.println("ob2 to string: "+ob2.toString());
  }

  public static void main(String[] args){
    Float_Class ob = new Float_Class();
    ob.constants();
    ob.constructors();
    ob.static_methods();
    ob.instance_methods();
  }
}