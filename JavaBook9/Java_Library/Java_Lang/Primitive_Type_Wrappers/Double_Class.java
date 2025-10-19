import java.lang.Double;

public class Double_Class{
  
  public void constants(){
    System.out.println("\nConstants");
    System.out.println(Double.MAX_VALUE);
    System.out.println(Double.MIN_VALUE);
    System.out.println(Double.MIN_NORMAL);
    System.out.println(Double.NEGATIVE_INFINITY);
    System.out.println(Double.POSITIVE_INFINITY);
    System.out.println(Double.NaN);
    System.out.println(Double.MAX_EXPONENT);
    System.out.println(Double.MIN_EXPONENT);
    System.out.println(Double.SIZE);
    System.out.println(Double.BYTES);
    System.out.println(Double.TYPE);
  }

  public void constructors(){
    System.out.println("\nConstructors");
    Double ob = Double.valueOf("10");
    System.out.println("ob value: "+ob.floatValue());
    ob = Double.valueOf(10);
    System.out.println("ob value: "+ob.floatValue());
    ob = Double.valueOf((float)10.5);
    System.out.println("ob value: "+ob.floatValue());
    ob = Double.valueOf((double)10.5);
    System.out.println("ob value: "+ob.floatValue());
    ob = Double.valueOf('A');
    System.out.println("ob value: "+ob.floatValue());
  }

  public void static_methods(){
    System.out.println("\nStatic Methods");
    Double ob1 = Double.valueOf("10.5");
    Double ob2 = Double.valueOf("-10.5");
    System.out.println("ob1 value: "+ob1.doubleValue());
    System.out.println("ob2 value: "+ob2.doubleValue());
    System.out.println("ob1 compare ob2: "+Double.compare(ob1, ob2));
    System.out.println("ob2 compare ob1: "+Double.compare(ob2, ob1));
    System.out.println("ob1 compare ob1: "+Double.compare(ob1, ob1));
    System.out.println("ob2 compare ob2: "+Double.compare(ob2, ob2));
    //
    System.out.println("Double to long bits for ob1: "+Double.doubleToLongBits(ob1));
    System.out.println("Double to long bits for ob2: "+Double.doubleToLongBits(ob2));
    //
    System.out.println("Double to long bits for ob1: "+Double.doubleToRawLongBits(ob1));
    System.out.println("Double to long bits for ob2: "+Double.doubleToRawLongBits(ob2));
    //
    System.out.println("Long bits to double for 10: "+Double.longBitsToDouble(10));
    System.out.println("Long bits to double for -10: "+Double.longBitsToDouble(-10));
    //
    System.out.println("Is ob1 finite: "+Double.isFinite(ob1));
    System.out.println("Is ob2 finite: "+Double.isFinite(ob2));
    //
    System.out.println("Is ob1 infinite: "+Double.isInfinite(ob1));
    System.out.println("Is ob2 infinite: "+Double.isInfinite(ob2));
    //
    System.out.println("Is ob1 NaN: "+Double.isNaN(ob1));
    System.out.println("Is ob2 NaN: "+Double.isNaN(ob2));
    //
    System.out.println("Max of ob1 and ob2: "+Double.max(ob1, ob2));
    //
    System.out.println("Min of ob1 and ob2: "+Double.min(ob1, ob2));
    //
    System.out.println("Sum of ob1 and ob2: "+Double.sum(ob1, ob2));
    //
    System.out.println("Parse \"10.5\" into double: "+Double.parseDouble("10.5"));
    System.out.println("Parse \"-10.5\" into double: "+Double.parseDouble("-10.5"));
    //
    System.out.println("ob1 to string: "+Double.toString(ob1));
    System.out.println("ob2 to string: "+Double.toString(ob2));
  }

  public void instance_methods(){
    System.out.println("\nInstance Methods");
    Double ob1 = Double.valueOf("10.5");
    Double ob2 = Double.valueOf("-10.5");
    System.out.println("ob1 value: "+ob1.doubleValue());
    System.out.println("ob2 value: "+ob2.doubleValue());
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
    System.out.println("ob1 in float format: "+ob1.floatValue());
    System.out.println("ob2 in float format: "+ob2.floatValue());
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
    Double_Class ob = new Double_Class();
    ob.constants();
    ob.constructors();
    ob.static_methods();
    ob.instance_methods();
  }
}