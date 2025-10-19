/*
 * The abstract class Number defines a superclass that is implemented by the classes that wrap
the numeric types byte, short, int, long, float, and double. Number has abstract methods that
return the value of the object in each of the different number formats.
Object->Throwable->Exception->RunTimeException->NumberFormatException
 */
 public class NumberClass{

  public void Byte(){
    try{
      System.out.println("\nByte");
      String st = "127";
      Byte byteOb = Byte.valueOf(st);
      //Byte byteOb = Byte.parseByte(st);
      System.out.println("byteOb value: "+byteOb.byteValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }

    try{
      System.out.println("\nByte");
      String st = "128";
      Byte byteOb = Byte.valueOf(st);
      //Byte byteOb = Byte.parseByte(st);
      System.out.println("byteOb value: "+byteOb.byteValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }

    try{
      System.out.println("\nByte");
      String st = "Byte";
      Byte byteOb = Byte.valueOf(st);
      //Byte byteOb = Byte.parseByte(st);
      System.out.println("byteOb value: "+byteOb.byteValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
  }

  public void Short(){
    try{
      System.out.println("\nShort");
      String st = "32767";
      Short shortOb = Short.valueOf(st);
      //Short shortOb = Short.parseShort(st);
      System.out.println("shortOb value: "+shortOb.shortValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }

    try{
      System.out.println("\nShort");
      String st = "32768";
      Short shortOb = Short.valueOf(st);
      //Short shortOb = Short.parseShort(st);
      System.out.println("shortOb value: "+shortOb.shortValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }

    try{
      System.out.println("\nShort");
      String st = "Short";
      Short shortOb = Short.valueOf(st);
      //Short shortOb = Short.parseShort(st);
      System.out.println("shortOb value: "+shortOb.shortValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
  }

  public void Integer(){
    try{
      System.out.println("\nInteger");
      String st = "2147483647";
      Integer integerOb = Integer.valueOf(st);
      //Integer integerOb = Integer.parseInt(st);
      System.out.println("integerOb value: "+integerOb.intValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }

    try{
      System.out.println("\nInteger");
      String st = "2147483648";
      Integer integerOb = Integer.valueOf(st);
      //Integer integerOb = Integer.parseInt(st);
      System.out.println("integerOb value: "+integerOb.intValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }

    try{
      System.out.println("\nInteger");
      String st = "Integer";
      Integer integerOb = Integer.valueOf(st);
      //Integer integerOb = Integer.parseInt(st);
      System.out.println("integerOb value: "+integerOb.intValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
  }

  public void Long(){
    try{
      System.out.println("\nLong");
      String st = "9223372036854775807";
      Long longOb = Long.valueOf(st);
      //Long longOb = Long.parseLong(st);
      System.out.println("longOb value: "+longOb.longValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }

    try{
      System.out.println("\nLong");
      String st = "9223372036854775808";
      Long longOb = Long.valueOf(st);
      //Long longOb = Long.parseLong(st);
      System.out.println("longOb value: "+longOb.longValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }

    try{
      System.out.println("\nLong");
      String st = "Long";
      Long longOb = Long.valueOf(st);
      //Long longOb = Long.parseLong(st);
      System.out.println("longOb value: "+longOb.longValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
  }

  public void Float(){
    try{
      System.out.println("\nFloat");
      String st = "3.4028235e38";
      Float floatOb = Float.valueOf(st);
      //Float floatOb = Float.parseFloat(st);
      System.out.println("floatOb value: "+floatOb.floatValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }

    try{
      System.out.println("\nFloat");
      String st = "3.4028235e39";
      Float floatOb = Float.valueOf(st);
      //Float floatOb = Float.parseFloat(st);
      System.out.println("floatOb value: "+floatOb.floatValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }

    try{
      System.out.println("\nFloat");
      String st = "Float";
      Float floatOb = Float.valueOf(st);
      //Float floatOb = Float.parseFloat(st);
      System.out.println("floatOb value: "+floatOb.floatValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
  }

  public void Double(){
    try{
      System.out.println("\nDouble");
      String st = "1.7976931348623157e308";
      Double doubleOb = Double.valueOf(st);
      //Double doubleOb = Double.parseDouble(st);
      System.out.println("doubleOb value: "+doubleOb.doubleValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }

    try{
      System.out.println("\nDouble");
      String st = "1.7976931348623157e309";
      Double doubleOb = Double.valueOf(st);
      //Double doubleOb = Double.parseDouble(st);
      System.out.println("doubleOb value: "+doubleOb.doubleValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }

    try{
      System.out.println("\nDouble");
      String st = "Double";
      Double doubleOb = Double.valueOf(st);
      //Double doubleOb = Double.parseDouble(st);
      System.out.println("doubleOb value: "+doubleOb.doubleValue());
    }catch(NumberFormatException e){
      System.out.println("NumberFormatException: "+e.toString());
      System.out.println("NumberFormatException message: "+e.getMessage());
      System.out.println("NumberFormatException cause: "+e.getCause());
      System.out.println("NumberFormatException class: "+e.getClass());
      System.out.println("NumberFormatException stack trace: "+e.getStackTrace());
    }finally{
      System.out.println("try-catch block executed!");
    }
  }

  @SuppressWarnings("static-access")
  public void byteMethods(){
    System.out.println("\nByte Methods");
    byte b = 127;
    Byte ob = Byte.valueOf(b);
    System.out.println("ob value: "+ob.byteValue());
    System.out.println("ob value in bytes: "+ob.BYTES);
    System.out.println("ob value in bits: "+ob.SIZE);
    System.out.println("ob max value: "+ob.MAX_VALUE);
    System.out.println("ob min value: "+ob.MIN_VALUE);
    System.out.println("ob type: "+ob.TYPE);
    System.out.println("ob class: "+ob.getClass());
    System.out.println("ob hash code: "+ob.hashCode());
    System.out.println("ob to string: "+ob.toString());
    byte b1 = -128;
    Byte ob1 = Byte.valueOf(b1);
    System.out.println("ob compare to ob1: "+ob.compareTo(ob1));
    System.out.println("ob equals ob1: "+ob.equals(ob1));
    System.out.println("ob equals b: "+ob.equals(b));
    System.out.println("ob decode: "+ob.decode("127"));
  }

  @SuppressWarnings("static-access")
  public void shortMethods(){
    System.out.println("\nShort Methods");
    short s = 32767;
    Short ob = Short.valueOf(s);
    System.out.println("ob value: "+ob.shortValue());
    System.out.println("ob value in bytes: "+ob.BYTES);
    System.out.println("ob value in bits: "+ob.SIZE);
    System.out.println("ob max value: "+ob.MAX_VALUE);
    System.out.println("ob min value: "+ob.MIN_VALUE);
    System.out.println("ob type: "+ob.TYPE);
    System.out.println("ob class: "+ob.getClass());
    System.out.println("ob hash code: "+ob.hashCode());
    System.out.println("ob to string: "+ob.toString());
    short s1 = -32768;
    Short ob1 = Short.valueOf(s1);
    System.out.println("ob compare to ob1: "+ob.compareTo(ob1));
    System.out.println("ob equals ob1: "+ob.equals(ob1));
    System.out.println("ob equals s: "+ob.equals(s));
    System.out.println("ob decode: "+ob.decode("32767"));
  }

  @SuppressWarnings("static-access")
  public void integerMethods(){
    System.out.println("\nInteger Methods");
    int i = 2147483647;
    Integer ob = Integer.valueOf(i);
    System.out.println("ob value: "+ob.intValue());
    System.out.println("ob value in bytes: "+ob.BYTES);
    System.out.println("ob value in bits: "+ob.SIZE);
    System.out.println("ob max value: "+ob.MAX_VALUE);
    System.out.println("ob min value: "+ob.MIN_VALUE);
    System.out.println("ob type: "+ob.TYPE);
    System.out.println("ob class: "+ob.getClass());
    System.out.println("ob hash code: "+ob.hashCode());
    System.out.println("ob to string: "+ob.toString());
    int i1 = -2147483648;
    Integer ob1 = Integer.valueOf(i1);
    System.out.println("ob compare to ob1: "+ob.compareTo(ob1));
    System.out.println("ob equals ob1: "+ob.equals(ob1));
    System.out.println("ob equals i: "+ob.equals(i));
    System.out.println("ob decode: "+ob.decode("2147483647"));
  }

  @SuppressWarnings("static-access")
  public void longMethods(){
    System.out.println("\nLong Methods");
    long l = 9223372036854775807L;
    Long ob = Long.valueOf(l);
    System.out.println("ob value: "+ob.longValue());
    System.out.println("ob value in bytes: "+ob.BYTES);
    System.out.println("ob value in bits: "+ob.SIZE);
    System.out.println("ob max value: "+ob.MAX_VALUE);
    System.out.println("ob min value: "+ob.MIN_VALUE);
    System.out.println("ob type: "+ob.TYPE);
    System.out.println("ob class: "+ob.getClass());
    System.out.println("ob hash code: "+ob.hashCode());
    System.out.println("ob to string: "+ob.toString());
    long l1 = -9223372036854775808L;
    Long ob1 = Long.valueOf(l1);
    System.out.println("ob compare to ob1: "+ob.compareTo(ob1));
    System.out.println("ob equals ob1: "+ob.equals(ob1));
    System.out.println("ob equals l: "+ob.equals(l));
    System.out.println("ob decode: "+ob.decode("9223372036854775807"));
  }

  @SuppressWarnings("static-access")
  public void floatMethods(){
    System.out.println("\nFloat Methods");
    float f = 3.4028235e38F;
    Float ob = Float.valueOf(f);
    System.out.println("ob value: "+ob.floatValue());
    System.out.println("ob value in bytes: "+ob.BYTES);
    System.out.println("ob value in bits: "+ob.SIZE);
    System.out.println("ob max value: "+ob.MAX_VALUE);
    System.out.println("ob min value: "+ob.MIN_VALUE);
    System.out.println("ob max exponent: "+ob.MAX_EXPONENT);
    System.out.println("ob min exponent: "+ob.MIN_EXPONENT);
    System.out.println("ob min normal: "+ob.MIN_NORMAL);
    System.out.println("ob negative infinity: "+ob.NEGATIVE_INFINITY);
    System.out.println("ob positive infinity: "+ob.POSITIVE_INFINITY);
    System.out.println("ob NaN: "+ob.NaN);
    System.out.println("ob type: "+ob.TYPE);
    System.out.println("ob class: "+ob.getClass());
    System.out.println("ob hash code: "+ob.hashCode());
    System.out.println("ob to string: "+ob.toString());
    float f1 = -3.4028235e38F;
    Float ob1 = Float.valueOf(f1);
    System.out.println("ob compare to ob1: "+ob.compareTo(ob1));
    System.out.println("ob equals ob1: "+ob.equals(ob1));
    System.out.println("ob equals f: "+ob.equals(f));
    //System.out.println("ob decode: "+ob.decode("3.4028235e38"));
    System.out.println("f compare f1: "+Float.compare(f, f1));
    System.out.println("f1 compare f: "+Float.compare(f1, f));
    System.out.println("f compare f: "+Float.compare(f, f));
  }

  public static void main(String args[]){
    NumberClass ob = new NumberClass();
    ob.Byte();
    ob.Short();
    ob.Integer();
    ob.Long();
    ob.Float();
    ob.Double();
    ob.byteMethods();
    ob.shortMethods();
    ob.integerMethods();
    ob.longMethods();
    ob.floatMethods();
  }
 }