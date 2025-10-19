import java.lang.Short;

public class Short_Class{
  
  public void constants(){
    System.out.println("\nShort Constants");
    System.out.println(Short.MIN_VALUE);
    System.out.println(Short.MAX_VALUE);
    System.out.println(Short.SIZE);
    System.out.println(Short.BYTES);
    System.out.println(Short.TYPE);
  }

  public void constructors(){
    System.out.println("\nShort Constructors");
    Short ob1 = Short.valueOf((short)1);
    Short ob2 = Short.valueOf((short)1.5);
    Short ob3 = Short.valueOf("2");
    Short ob4 = Short.valueOf((short)'3');
    System.out.println("ob1 value: "+ob1.shortValue());
    System.out.println("ob2 value: "+ob2.shortValue());
    System.out.println("ob3 value: "+ob3.shortValue());
    System.out.println("ob4 value: "+ob4.shortValue());
    ob1 = Short.valueOf((short)-1);
    System.out.println("ob1 value: "+ob1.shortValue());
  }

  public void static_methods(){
    System.out.println("\nShort Static Methods");
    Short ob1 = Short.parseShort("10");
    System.out.println("ob1 value: "+ob1.shortValue());
    //
    Short ob2 = Short.valueOf("1010", 2);
    System.out.println("ob2 value: "+ob2.shortValue());
    ob2 = Short.valueOf("10", 8);
    System.out.println("ob2 value: "+ob2.shortValue());
    ob2 = Short.valueOf("10", 16);
    System.out.println("ob2 value: "+ob2.shortValue());
    //
    ob2 = Short.valueOf((short)32767);
    System.out.println("ob2 value: "+ob2.shortValue());
    ob2 = Short.valueOf((short)-32768);
    System.out.println("ob2 value: "+ob2.shortValue());
    //
    System.out.println("ob1 to string: "+Short.toString(ob1));
    System.out.println("ob2 to string: "+Short.toString(ob2));
    //
    ob1 = Short.valueOf((short)32767);
    System.out.println("ob1 to unsigned int: "+Short.toUnsignedInt(ob1));
    System.out.println("ob2 to unsigned int: "+Short.toUnsignedInt(ob2));
    //
    System.out.println("ob1 to unsigned long: "+Short.toUnsignedLong(ob1));
    System.out.println("ob2 to unsigned long: "+Short.toUnsignedLong(ob2));
    //
    System.out.println("ob1 compare ob2: "+Short.compare(ob1, ob2));
    System.out.println("ob2 compare ob1: "+Short.compare(ob2, ob1));
    System.out.println("ob1 compare ob1: "+Short.compare(ob1, ob1));
    System.out.println("ob2 compare ob2: "+Short.compare(ob2, ob2));
    //
    System.out.println("string 32767 decode to short: "+Short.decode("32767"));
    System.out.println("string -32768 decode to short: "+Short.decode("-32768"));
    //System.out.println("string 32768 decode to short: "+Short.decode("32768")); NumberFormatException
    System.out.println("string 07 decode to short: "+Short.decode("07"));
    System.out.println("string -07 decode to short: "+Short.decode("-07"));
    System.out.println("string 0x16 decode to short: "+Short.decode("0x16"));
    System.out.println("string -0x16 decode to short: "+Short.decode("-0x16"));
    //
    System.out.println("short 32767 hashcode: "+Short.hashCode((short)32767));
    System.out.println("short -32768 hashcode: "+Short.hashCode((short)-32768));
  }

  public void instance_methods(){
    System.out.println("\nShort Instance Methods");
    Short ob1 = Short.valueOf((short)32767);
    System.out.println("ob1 value: "+ob1.shortValue());
    //
    System.out.println("ob1 value in byte format: "+ob1.byteValue());
    //
    System.out.println("ob1 value in int format: "+ob1.intValue());
    //
    System.out.println("ob1 value in long format: "+ob1.longValue());
    //
    System.out.println("ob1 value in float format: "+ob1.floatValue());
    //
    System.out.println("ob1 value in double format: "+ob1.doubleValue());
    //
    System.out.println("ob1 to string: "+ob1.toString());
    //
    Short ob2 = Short.valueOf((short)-32768);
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
    Short_Class ob = new Short_Class();
    ob.constants();
    ob.constructors();
    ob.static_methods();
    ob.instance_methods();  
  }
}