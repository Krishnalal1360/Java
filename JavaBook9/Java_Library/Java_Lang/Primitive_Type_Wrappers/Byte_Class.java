import java.lang.Byte;

public class Byte_Class{
  
  public void constants(){
    System.out.println("\nByte Constants");
    System.out.println(Byte.MIN_VALUE);
    System.out.println(Byte.MAX_VALUE);
    System.out.println(Byte.SIZE);
    System.out.println(Byte.BYTES);
    System.out.println(Byte.TYPE);
  }

  public void constructors(){
    System.out.println("\nByte Constructors");
    Byte ob1 = Byte.valueOf((byte)1);
    Byte ob2 = Byte.valueOf((byte)1.5);
    Byte ob3 = Byte.valueOf("2");
    Byte ob4 = Byte.valueOf((byte)'3');
    System.out.println("ob1 value: "+ob1.byteValue());
    System.out.println("ob2 value: "+ob2.byteValue());
    System.out.println("ob3 value: "+ob3.byteValue());
    System.out.println("ob4 value: "+ob4.byteValue());
    ob1 = Byte.valueOf((byte)-1);
    System.out.println("ob1 value: "+ob1.byteValue());
  }

  public void static_methods(){
    System.out.println("\nByte Static Methods");
    Byte ob1 = Byte.parseByte("10");
    System.out.println("ob1 value: "+ob1.byteValue());
    //
    Byte ob2 = Byte.valueOf("1010", 2);
    System.out.println("ob2 value: "+ob2.byteValue());
    ob2 = Byte.valueOf("10", 8);
    System.out.println("ob2 value: "+ob2.byteValue());
    ob2 = Byte.valueOf("10", 16);
    System.out.println("ob2 value: "+ob2.byteValue());
    //
    ob2 = Byte.valueOf((byte)127);
    System.out.println("ob2 value: "+ob2.byteValue());
    ob2 = Byte.valueOf((byte)-128);
    System.out.println("ob2 value: "+ob2.byteValue());
    //
    System.out.println("ob1 to string: "+Byte.toString(ob1));
    System.out.println("ob2 to string: "+Byte.toString(ob2));
    //
    ob1 = Byte.valueOf((byte)127);
    System.out.println("ob1 to unsigned int: "+Byte.toUnsignedInt(ob1));
    System.out.println("ob2 to unsigned int: "+Byte.toUnsignedInt(ob2));
    //
    System.out.println("ob1 to unsigned long: "+Byte.toUnsignedLong(ob1));
    System.out.println("ob2 to unsigned long: "+Byte.toUnsignedLong(ob2));
    //
    System.out.println("ob1 compare ob2: "+Byte.compare(ob1, ob2));
    System.out.println("ob2 compare ob1: "+Byte.compare(ob2, ob1));
    System.out.println("ob1 compare ob1: "+Byte.compare(ob1, ob1));
    System.out.println("ob2 compare ob2: "+Byte.compare(ob2, ob2));
    //
    System.out.println("string 127 decode to byte: "+Byte.decode("127"));
    System.out.println("string -128 decode to byte: "+Byte.decode("-128"));
    //System.out.println("string 128 decode to byte: "+Byte.decode("128")); NumberFormatException
    System.out.println("string 07 decode to byte: "+Byte.decode("07"));
    System.out.println("string -07 decode to byte: "+Byte.decode("-07"));
    System.out.println("string 0x16 decode to byte: "+Byte.decode("0x16"));
    System.out.println("string -0x16 decode to byte: "+Byte.decode("-0x16"));
    //
    System.out.println("byte 127 hashcode: "+Byte.hashCode((byte)127));
    System.out.println("byte -128 hashcode: "+Byte.hashCode((byte)-128));
  }

  public void instance_methods(){
    System.out.println("\nByte Instance Methods");
    Byte ob1 = Byte.valueOf((byte)127);
    System.out.println("ob1 value: "+ob1.byteValue());
    //
    System.out.println("ob1 value in short format: "+ob1.intValue());
    //
    System.out.println("ob1 value in int format: "+ob1.shortValue());
    //
    System.out.println("ob1 value in long format: "+ob1.longValue());
    //
    System.out.println("ob1 value in float format: "+ob1.floatValue());
    //
    System.out.println("ob1 value in double format: "+ob1.doubleValue());
    //
    System.out.println("ob1 to string: "+ob1.toString());
    //
    Byte ob2 = Byte.valueOf((byte)-128);
    System.out.println("ob2 value: "+ob2.byteValue());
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
    Byte_Class ob = new Byte_Class();
    ob.constants();
    ob.constructors();
    ob.static_methods();
    ob.instance_methods();  
  }
}