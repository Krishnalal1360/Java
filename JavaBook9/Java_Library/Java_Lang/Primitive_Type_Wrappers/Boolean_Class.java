import java.lang.Boolean;

public class Boolean_Class{

  public void constants(){
    System.out.println("\nBoolean Constants");
    System.out.println(Boolean.TRUE);
    System.out.println(Boolean.FALSE);
    System.out.println(Boolean.TYPE);
  }

  public void constructors(){
    System.out.println("\nBoolean Constructors");
    Boolean ob1 = Boolean.valueOf("true");
    Boolean ob2 = Boolean.valueOf("false");
    System.out.println("ob1 value: "+ob1.booleanValue());
    System.out.println("ob2 value: "+ob2.booleanValue());
  }

  public void static_methods(){
    System.out.println("\nBoolean Static Methods");
    Boolean ob1 = Boolean.parseBoolean("true");
    Boolean ob2 = Boolean.parseBoolean("True");
    System.out.println("ob1 value: "+ob1.booleanValue());
    System.out.println("ob2 value: "+ob2.booleanValue());
    ob1 = Boolean.valueOf("false");
    ob2 = Boolean.valueOf("False");
    System.out.println("ob1 value: "+ob1.booleanValue());
    System.out.println("ob2 value: "+ob2.booleanValue());
    //
    ob1 = Boolean.valueOf(true);
    ob2 = Boolean.valueOf(false);
    System.out.println("ob1 value: "+ob1.booleanValue());
    System.out.println("ob2 value: "+ob2.booleanValue());
    //
    System.out.println("ob1 compare ob2: "+Boolean.compare(ob1, ob2));
    System.out.println("ob2 compare ob1: "+Boolean.compare(ob2, ob1));
    System.out.println("ob1 compare ob1: "+Boolean.compare(ob1, ob1));
    System.out.println("ob2 compare ob2: "+Boolean.compare(ob2, ob2));
    //
    System.setProperty("feature.enabled", "true");
    boolean result = Boolean.getBoolean("feature.enabled");
    System.out.println("result: "+result);
    //
    System.out.println("AND of ob1 and ob2: "+Boolean.logicalAnd(ob1, ob2));
    //
    System.out.println("OR of ob1 and ob2: "+Boolean.logicalOr(ob1, ob2));
    //
    System.out.println("XOR of ob1 and ob2: "+Boolean.logicalXor(ob1, ob2));
  }

  public void instance_methods(){
    System.out.println("\nBoolean Instance Methods");
    Boolean ob1 = Boolean.valueOf("true");  
    Boolean ob2 = Boolean.valueOf("false");
    System.out.println("Hashcode of ob1: "+ob1.hashCode());
    System.out.println("Hashcode of ob2: "+ob2.hashCode());
    //
    System.out.println("ob1 to string: "+ob1.toString());
    System.out.println("ob2 to string: "+ob2.toString());
    //
    System.out.println("ob1.compareTo(ob2): "+ob1.compareTo(ob2));
    System.out.println("ob2.compareTo(ob1): "+ob2.compareTo(ob1));
    System.out.println("ob1.compareTo(ob1): "+ob1.compareTo(ob1));
    System.out.println("ob2.compareTo(ob2): "+ob2.compareTo(ob2));
    //
    System.out.println("ob1.equals(ob2): "+ob1.equals(ob2));
    System.out.println("ob2.equals(ob1): "+ob2.equals(ob1));
    System.out.println("ob1.equals(ob1): "+ob1.equals(ob1));
    System.out.println("ob2.equals(ob2): "+ob2.equals(ob2));
  }
  
  public static void main(String[] args){
    Boolean_Class ob = new Boolean_Class();
    ob.constants();
    ob.constructors();
    ob.static_methods();
    ob.instance_methods();
  }
}