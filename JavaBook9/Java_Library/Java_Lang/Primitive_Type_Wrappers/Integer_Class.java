import java.lang.Integer;

public class Integer_Class{
  
  public void constants(){
    System.out.println("\nInteger Constants");
    System.out.println(Integer.MIN_VALUE);
    System.out.println(Integer.MAX_VALUE);
    System.out.println(Integer.SIZE);
    System.out.println(Integer.BYTES);
    System.out.println(Integer.TYPE);
  }

  public void constructors(){
    System.out.println("\nInteger Constructors");
    Integer ob1 = Integer.valueOf((int)1);
    Integer ob2 = Integer.valueOf((int)1.5);
    Integer ob3 = Integer.valueOf("2");
    Integer ob4 = Integer.valueOf((int)'3');
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("ob2 value: "+ob2.intValue());
    System.out.println("ob3 value: "+ob3.intValue());
    System.out.println("ob4 value: "+ob4.intValue());
    ob1 = Integer.valueOf((int)-1);
    System.out.println("ob1 value: "+ob1.intValue());
  }

  public void static_parsing_conversion(){
    System.out.println("\nInteger Static Parsing Conversion Methods");
    Integer ob1 = Integer.parseInt("10");
    System.out.println("ob1 value: "+ob1.intValue());
    //
    Integer ob2 = Integer.valueOf("1010", 2);
    System.out.println("ob2 value: "+ob2.intValue());
    ob2 = Integer.valueOf("10", 8);
    System.out.println("ob2 value: "+ob2.intValue());
    ob2 = Integer.valueOf("10", 16);
    System.out.println("ob2 value: "+ob2.intValue());
    //
    ob2 = Integer.valueOf((int)2147483647);
    System.out.println("ob2 value: "+ob2.intValue());
    ob2 = Integer.valueOf((int)-2147483648);
    System.out.println("ob2 value: "+ob2.intValue());
    //
    ob2 = Integer.valueOf("2147483647");
    System.out.println("ob2 value: "+ob2.intValue());
    ob2 = Integer.valueOf("-2147483648");
    System.out.println("ob2 value: "+ob2.intValue());
    //
    System.out.println("ob1 to string: "+Integer.toString(ob1));
    System.out.println("ob2 to string: "+Integer.toString(ob2));
    //
    System.out.println("10 to string of radix 10: "+Integer.toString(10));
    System.out.println("10 to string of radix 2: "+Integer.toString(10, 2));
    System.out.println("10 to string of radix 8: "+Integer.toString(10, 8));
    System.out.println("10 to string of radix 16: "+Integer.toString(10, 16));
    //
    System.out.println("10 to unsigned string of radix 10: "+Integer.toUnsignedString(10));
    System.out.println("10 to unsigned string of radix 2: "+Integer.toUnsignedString(10, 2));
    System.out.println("10 to unsigned string of radix 8: "+Integer.toUnsignedString(10, 8));
    System.out.println("10 to unsigned string of radix 16: "+Integer.toUnsignedString(10, 16));
    //
    System.out.println("10 to binary string: "+Integer.toBinaryString(10));
    System.out.println("10 to octal string: "+Integer.toOctalString(10));
    System.out.println("10 to hexadecimal string: "+Integer.toHexString(10));
    //
    System.out.println("string 2147483647 decode to int: "+Integer.decode("2147483647"));
    System.out.println("string -2147483648 decode to int: "+Integer.decode("-2147483648"));
    //System.out.println("string 2147483648 decode to int: "+Integer.decode("2147483648")); NumberFormatException
    System.out.println("string 07 decode to int: "+Integer.decode("07"));
    System.out.println("string -07 decode to int: "+Integer.decode("-07"));
    System.out.println("string 0x16 decode to int: "+Integer.decode("0x16"));
    System.out.println("string -0x16 decode to int: "+Integer.decode("-0x16"));
    //
    System.out.println("integer 2147483647 hashcode: "+Integer.hashCode((int)2147483647));
    System.out.println("integer -2147483648 hashcode: "+Integer.hashCode(-2147483648));
  }

  public void static_arithmetic_comparison(){
    System.out.println("\nInteger Static Arithmetic Comparison Methods");
    Integer ob1 = Integer.valueOf((int)2147483647);
    Integer ob2 = Integer.valueOf((int)-2147483648);
    System.out.println("ob1 compare ob2: "+Integer.compare(ob1, ob2));
    System.out.println("ob2 compare ob1: "+Integer.compare(ob2, ob1));
    System.out.println("ob1 compare ob1: "+Integer.compare(ob1, ob1));
    System.out.println("ob2 compare ob2: "+Integer.compare(ob2, ob2));
    //
    ob1 = Integer.valueOf(25);
    ob2 = Integer.valueOf(4);
    System.out.println("ob1 compare unsigned ob2: "+Integer.compareUnsigned(ob1, ob2));
    System.out.println("ob2 compare unsigned ob1: "+Integer.compareUnsigned(ob2, ob1));
    System.out.println("ob1 compare unsigned ob1: "+Integer.compareUnsigned(ob1, ob1));
    System.out.println("ob2 compare unsigned ob2: "+Integer.compareUnsigned(ob2, ob2));
    //
    System.out.println("divide unsigned(ob1, ob2): "+Integer.divideUnsigned(ob1, ob2));
    System.out.println("divide unsigned(ob2, ob1): "+Integer.divideUnsigned(ob2, ob1));
    //
    System.out.println("remainder unsigned(ob1, ob2): "+Integer.remainderUnsigned(ob1, ob2));
    System.out.println("remainder unsigned(ob2, ob1): "+Integer.remainderUnsigned(ob2, ob1));
  }

  public void static_bitwise_operation(){
    System.out.println("\nInteger Static Bitwise Operations");
    Integer ob1 = Integer.valueOf("10");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("Highest one bit in 10: "+Integer.highestOneBit(ob1));
    //
    System.out.println("Lowest one bit in 10: "+Integer.lowestOneBit(ob1));
    //
    ob1 = Integer.valueOf("1");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("No. of leading zeros in 1: "+Integer.numberOfLeadingZeros(ob1));
    //
    ob1 = Integer.valueOf("8");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("No. of trailing zeros in 8: "+Integer.numberOfTrailingZeros(ob1));
    //
    ob1 = Integer.valueOf("12");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("No. of bits in 12: "+Integer.bitCount(ob1));
    ob1 = Integer.valueOf("15");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("No. of bits in 15: "+Integer.bitCount(ob1));
    //
    ob1 = Integer.valueOf("11");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("11 is rotated left by 2: "+Integer.rotateLeft(ob1, 2));
    //
    ob1 = Integer.valueOf("2");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("2 is rotated right by 2: "+Integer.rotateRight(ob1, 2));
    //
    ob1 = Integer.valueOf("15");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("Number of bits in 15: "+Integer.bitCount(ob1));
    ob1 = Integer.valueOf("0");      
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("Number of bits in 0: "+Integer.bitCount(ob1));
    //
    ob1 = Integer.valueOf("1");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("Reverse bits of 3: "+Integer.reverse(ob1));
    //
    ob1 = Integer.valueOf("1");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("Reverse Bytes of 1: "+Integer.reverseBytes(ob1));
    //
    ob1 = Integer.valueOf("10");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("ob1 sign value: "+Integer.signum(ob1));
    ob1 = Integer.valueOf("-10");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("ob1 sign value: "+Integer.signum(ob1));
    ob1 = Integer.valueOf("0");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("ob1 sign value: "+Integer.signum(ob1));
    //
    ob1 = Integer.valueOf("10");
    Integer ob2 = Integer.valueOf("-10");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("ob2 value: "+ob2.intValue());
    System.out.println("max of ob1 and ob2: "+Integer.max(ob1, ob2));
    ob2 = Integer.valueOf("10");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("ob2 value: "+ob2.intValue());
    System.out.println("max of ob1 and ob2: "+Integer.max(ob1, ob2));
    //
    ob1 = Integer.valueOf("10");
    ob2 = Integer.valueOf("-10");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("ob2 value: "+ob2.intValue());
    System.out.println("min of ob1 and ob2: "+Integer.min(ob1, ob2));
    ob2 = Integer.valueOf("10");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("ob2 value: "+ob2.intValue());
    System.out.println("min of ob1 and ob2: "+Integer.min(ob1, ob2));
    //
    System.out.println("sum of ob1 and ob2: "+Integer.sum(ob1, ob2));
    //
    ob2 = Integer.valueOf("-10");
    System.out.println("ob1 hashcode: "+Integer.hashCode(ob1.intValue()));
    System.out.println("ob2 hashcode: "+Integer.hashCode(ob2.intValue()));
  }

  public void instance_methods(){
    System.out.println("\nInteger Instance Methods");
    Integer ob1 = Integer.valueOf((int)2147483647);
    System.out.println("ob1 value: "+ob1.intValue());
    //
    System.out.println("ob1 value in byte format: "+ob1.byteValue());
    //
    System.out.println("ob1 value in short format: "+ob1.shortValue());
    //
    System.out.println("ob1 value in long format: "+ob1.longValue());
    //
    System.out.println("ob1 value in float format: "+ob1.floatValue());
    //
    System.out.println("ob1 value in double format: "+ob1.doubleValue());
    //
    System.out.println("ob1 to string: "+ob1.toString());
    //
    Integer ob2 = Integer.valueOf((int)-2147483648);
    System.out.println("ob2 value: "+ob2.intValue());
    System.out.println("ob1 compare to ob2: "+ob1.compareTo(ob2));
    System.out.println("ob2 compare to ob1: "+ob2.compareTo(ob1));
    System.out.println("ob1 compare to ob1: "+ob1.compareTo(ob1));
    System.out.println("ob2 compare to ob2: "+ob2.compareTo(ob2));
    //
    System.out.println("ob1 equals ob2: "+ob1.equals(ob2));
    System.out.println("ob2 equals ob1: "+ob2.equals(ob1));
    System.out.println("ob1 equals ob1: "+ob1.equals(ob1));
    System.out.println("ob2 equals ob2: "+ob2.equals(ob2));
    //
    System.out.println("ob1 hashcode: "+ob1.hashCode());
    System.out.println("ob2 hashcode: "+ob2.hashCode());
  }

  public static void main(String[] args){
    Integer_Class ob = new Integer_Class();
    ob.constants();
    ob.constructors();
    ob.static_parsing_conversion();
    ob.static_arithmetic_comparison();
    ob.static_bitwise_operation();  
    ob.instance_methods();  
  }
}