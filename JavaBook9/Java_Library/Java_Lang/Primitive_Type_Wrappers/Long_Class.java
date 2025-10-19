import java.lang.Long;

public class Long_Class{
  
  public void constants(){
    System.out.println("\nConstants");
    System.out.println(Long.MAX_VALUE);
    System.out.println(Long.MIN_VALUE);
    System.out.println(Long.TYPE);
    System.out.println(Long.SIZE);
    System.out.println(Long.BYTES);
  }

  public void constructors(){
    System.out.println("\nConstructors");
    Long ob1 = Long.valueOf("10");
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.valueOf((long)10);
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.valueOf((long)(-10));
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.valueOf((long)10.55f);
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.valueOf((long)20.65d);
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.valueOf((long)'A');
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.valueOf((long)'0');
    System.out.println("ob1 value: "+ob1.longValue());
  }

  public void parsing_decoding(){
    System.out.println("\nParsing Decoding");
    Long ob1 = Long.parseLong("10");
    System.out.println("ob1 value: "+ob1.longValue());
    //
    ob1 = Long.parseLong("10", 2);
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.parseLong("10", 8);
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.parseLong("10", 10);
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.parseLong("10", 16);
    System.out.println("ob1 value: "+ob1.longValue());
    //
    ob1 = Long.valueOf("10");
    System.out.println("ob1 value: "+ob1.longValue());
    //
    ob1 = Long.valueOf("10", 2);
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.valueOf("10", 8);
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.valueOf("10", 10);
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.valueOf("10", 16);
    System.out.println("ob1 value: "+ob1.longValue());
    //
    ob1 = Long.decode("10");
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.decode("010");
    System.out.println("ob1 value: "+ob1.longValue());
    ob1 = Long.decode("0x10");
    System.out.println("ob1 value: "+ob1.longValue());
  }
  
  public void string_conversion(){
    System.out.println("\nString Conversion");
    Long ob1 = Long.valueOf("10");
    System.out.println("ob1 to string of radix 10: "+Long.toString(ob1));
    //
    System.out.println("ob1 to string of radix 2: "+Long.toString(ob1, 2));
    //
    System.out.println("ob1 to string of radix 8: "+Long.toString(ob1, 8));
    //
    System.out.println("ob1 to string of radix 10: "+Long.toString(ob1, 10));
    //
    System.out.println("ob1 to string of radix 16: "+Long.toString(ob1, 16));
    //
    System.out.println("ob1 to string: "+ob1.toString());
    //
    System.out.println("ob1 to Binary string: "+Long.toBinaryString(ob1));
    //
    System.out.println("ob1 to Hex string: "+Long.toHexString(ob1));
    //
    System.out.println("ob1 to Octal string: "+Long.toOctalString(ob1));
  }

  public void comparison(){
    System.out.println("\nComparison");
    Long ob1 = Long.valueOf("10");
    Long ob2 = Long.valueOf("-10");
    System.out.println("ob1 value: "+ob1.intValue());
    System.out.println("ob2 value: "+ob2.intValue());
    System.out.println("ob1 compare ob2: "+Long.compare(ob1, ob2));
    System.out.println("ob2 compare ob1: "+Long.compare(ob2, ob1));
    System.out.println("ob1 compare ob1: "+Long.compare(ob1, ob1));
    System.out.println("ob2 compare ob2: "+Long.compare(ob2, ob2));
    //
    System.out.println("ob1 compare to ob2: "+ob1.compareTo(ob2));
    System.out.println("ob2 compare to ob1: "+ob2.compareTo(ob1));
    System.out.println("ob1 compare to ob1: "+ob1.compareTo(ob1));
    System.out.println("ob2 compare to ob2: "+ob2.compareTo(ob2));
    //
    System.out.println("ob1 equals ob2: "+ob1.equals(ob2));
    System.out.println("ob2 equals ob1: "+ob2.equals(ob1));
    System.out.println("ob1 equals ob1: "+ob1.equals(ob1));
    System.out.println("ob2 equals ob2: "+ob2.equals(ob2));
  }

  public void hashing_conversion(){
    System.out.println("\nHashing Conversion");
    Long ob1 = Long.valueOf("10");
    System.out.println("ob1 hashcode: "+Long.hashCode(ob1));
    //
    System.out.println("ob1 hashcode: "+ob1.hashCode());
    //
    System.out.println("ob1 in byte format: "+ob1.byteValue());
    //
    System.out.println("ob1 in short format: "+ob1.shortValue());
    //
    System.out.println("ob1 in int format: "+ob1.intValue());
    //
    System.out.println("ob1 in float format: "+ob1.floatValue());
    //
    System.out.println("ob1 in double format: "+ob1.doubleValue());
  }

  public void bitwise_utility(){
    System.out.println("\nBitwise Utility");
    Long ob1 = Long.valueOf("10");
    System.out.println("ob1 value: "+ob1.longValue());
    System.out.println("ob1 bit count: "+Long.bitCount(ob1));
    //
    ob1 = Long.valueOf("1");
    System.out.println("ob1 value: "+ob1.longValue());
    System.out.println("Reverse bit of 1: "+Long.reverse(ob1));
    //
    System.out.println("Reverse Bytes of 1: "+Long.reverseBytes(ob1));
    //
    System.out.println("Sign of 1: "+Long.signum(ob1));
    ob1 = Long.valueOf("-1");
    System.out.println("Sign of -1: "+Long.signum(ob1));
    ob1 = Long.valueOf("0");
    System.out.println("Sign of 0: "+Long.signum(ob1));
    //
    ob1 = Long.valueOf("1");
    System.out.println("ob1 value: "+ob1.longValue());
    System.out.println("Rotate left 1 by 1: "+Long.rotateLeft(1, 1));
    //
    System.out.println("Rotate right 1 by 1: "+Long.rotateRight(1, 1));
    //
    ob1 = Long.valueOf("3");
    System.out.println("ob1 value: "+ob1.longValue());
    System.out.println("Highest 1 bit of 3: "+Long.highestOneBit(3));
    //
    System.out.println("Lowest 1 bit of 3: "+Long.lowestOneBit(3));
    //
    ob1 = Long.valueOf("4");
    System.out.println("ob1 value: "+ob1.longValue());
    System.out.println("Number of leading zeros in 4: "+Long.numberOfLeadingZeros(4));
    //
    System.out.println("Number of trailing zeros in 4: "+Long.numberOfTrailingZeros(4));
  }

  public void unsigned_arithmetic(){
    System.out.println("\nUnsigned Arithmetic");
    Long ob1 = Long.valueOf("10");
    Long ob2 = Long.valueOf("20");
    System.out.println("ob1 value: "+ob1.longValue());
    System.out.println("ob2 value: "+ob2.longValue());
    //
    System.out.println("ob1 unsigned compare ob2: "+Long.compareUnsigned(ob1, ob2));
    System.out.println("ob2 unsigned compare ob1: "+Long.compareUnsigned(ob2, ob1));
    System.out.println("ob1 unsigned compare ob1: "+Long.compareUnsigned(ob1, ob1));
    System.out.println("ob2 unsigned compare ob2: "+Long.compareUnsigned(ob2, ob2));
    //
    ob1 = Long.valueOf("4");
    ob2 = Long.valueOf("5");
    System.out.println("ob1 value: "+ob1.longValue());
    System.out.println("ob2 value: "+ob2.longValue());
    System.out.println("ob1 divide unsigned ob2: "+Long.divideUnsigned(ob1, ob2));
    System.out.println("ob2 divide unsigned ob1: "+Long.divideUnsigned(ob2, ob1));
    //
    System.out.println("ob1 remainder unsigned ob2: "+Long.remainderUnsigned(ob1, ob2));
    System.out.println("ob2 remainder unsigned ob1: "+Long.remainderUnsigned(ob2, ob1));
    //
    ob1 = Long.valueOf("10");
    ob2 = Long.valueOf("-10");
    System.out.println("ob1 value: "+ob1.longValue());
    System.out.println("ob2 value: "+ob2.longValue());
    System.out.println("ob1 to unsigned string: "+Long.toUnsignedString(ob1));
    System.out.println("ob2 to unsigned string: "+Long.toUnsignedString(ob2));
    //
    System.out.println("ob1 to unsigned string of radix 2: "+Long.toUnsignedString(ob1, 2));
    System.out.println("ob1 to unsigned string of radix 8: "+Long.toUnsignedString(ob1, 8));
    System.out.println("ob1 to unsigned string of radix 10: "+Long.toUnsignedString(ob1, 10));
    System.out.println("ob1 to unsigned string of radix 16: "+Long.toUnsignedString(ob1, 16));
    //
    ob1 = Long.parseUnsignedLong("10");
    System.out.println("ob1 value: "+ob1.longValue());
    //ob2 = Long.parseUnsignedLong("-10");
    //System.out.println("ob2 value: "+ob2.longValue());
    //
    System.out.println("ob1 parse unsigned long 10 of radix 2: "+Long.parseUnsignedLong("10", 2));
    System.out.println("ob1 parse unsigned long 10 of radix 8: "+Long.parseUnsignedLong("10", 8));
    System.out.println("ob1 parse unsigned long 10 of radix 10: "+Long.parseUnsignedLong("10", 10));
    System.out.println("ob1 parse unsigned long 10 of radix 16: "+Long.parseUnsignedLong("10", 16));
  }

  public static void main(String[] args){
    Long_Class ob = new Long_Class();
    ob.constants();
    ob.constructors();
    ob.parsing_decoding();
    ob.string_conversion();
    ob.comparison();
    ob.hashing_conversion();
    ob.bitwise_utility();
    ob.unsigned_arithmetic();
  }
}