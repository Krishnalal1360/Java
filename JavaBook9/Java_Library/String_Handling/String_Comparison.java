import java.lang.String;

public class String_Comparison{
  
  public void equals(String st1, String st2){
    System.out.println("\nEquals");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    if(st1.equals(st2) == true){
      System.out.println("Both strings data are equal!");
    }else{
      System.out.println("Both strings data are not equal!!");
    }
  }

  public void equalsIgnoreCase(String st1, String st2){
    System.out.println("\nEqualsIgnoreCase");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    if(st1.equalsIgnoreCase(st2) == true){
      System.out.println("Both strings data are equal irrespective of case!");
    }else{
      System.out.println("Both strings data are not equal irrespective of case!!");
    }
  }

  public void regionMatches(String st1, int startIndex1, String st2, int startIndex2, int numberOfChars){
    boolean result = false;
    System.out.println("\nRegionMatches");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    result = st1.regionMatches(startIndex1, st2, startIndex2, numberOfChars);
    if(result == true){
      System.out.println("Second String substring matches with First String!");
    }else{
      System.out.println("Second String substring not matches with First String!");
    }
  }

  public void startsWith(String st1, String st2){
    System.out.println("\nStartsWith");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    if(st1.startsWith(st2) == true){
      System.out.println("First String starts with Second String!");
    }else{
      System.out.println("First String does not starts with Second String!");
    }
  }

  public void startsWith(String st1, String st2, int startIndex1){
    System.out.println("\nStartsWith");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    if(st1.startsWith(st2, startIndex1) == true){
      System.out.println("First String starts with Second String from given index!");
    }else{
      System.out.println("First String does not starts with Second String from given index!");
    }
  }

  public void endsWith(String st1, String st2){
    System.out.println("\nEndsWith");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    if(st1.endsWith(st2) == true){
      System.out.println("First String ends with Second String!");
    }else{
      System.out.println("First String does not ends with Second String!");
    }
  }

  public void equality(String st1, String st2){
    System.out.println("\nEquality");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    if(st1 == st2){
      System.out.println("Both strings address are equal!");
    }else{
      System.out.println("Both strings address are not equal!");
    }
  }

  public void compareTo(String st1, String st2){
    System.out.println("\nCompareTo");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    if(st1.compareTo(st2) < 0){
      System.out.println("String st1 comes before String st2 in dictionary!");
    }else if(st1.compareTo(st2) > 0){
      System.out.println("String st1 comes after String st2 in dictionary!");
    }else{
      System.out.println("Both strings data are equal!");
    }
  }

  public static void main(String[] args){
    String st1 = "Java";
    String st2 = "java";
    int ind1, ind2, numchar;
    String_Comparison ob = new String_Comparison();
    ob.equals(st1, st2);
    ob.equalsIgnoreCase(st1, st2);
    st2 = "Java";
    ob.equals(st1, st2);
    ob.equalsIgnoreCase(st1, st2);
    String st3 = "JavaScript";
    ob.equals(st1, st3);
    ob.equalsIgnoreCase(st1, st3);
    ind1 = 0;
    ind2 = 0;
    numchar = 4;
    ob.regionMatches(st1, ind1, st3, ind2, numchar);
    ind1 = 0;
    ind2 = 4;
    numchar = 6;
    ob.regionMatches(st1, ind1, st3, ind2, numchar);
    st1 = "Java";
    st2 = "J";
    ob.startsWith(st1, st2);
    st1 = "JavaScript";
    st2 = "Java";
    ob.startsWith(st1, st2);
    ind1 = 0;
    st1 = "JavaScript";
    st2 = "Java";
    ob.startsWith(st1, st2, ind1);
    ind1 = 4;
    st1 = "JavaScript";
    st2 = "Java";
    ob.startsWith(st1, st2, ind1);
    st1 = "JavaScript";
    st2 = "Java";
    ob.endsWith(st1, st2);
    st1 = "JavaScript";
    st2 = "Script";
    ob.endsWith(st1, st2);
    st1 = "Java";
    st2 = "JavaScript";
    ob.equality(st1, st2);
    st1 = "Java";
    st2 = st1;
    ob.equality(st1, st2);
    st1 = "Java";
    st2 = "Java";
    ob.compareTo(st1, st2);
    st1 = "JavA";
    st2 = "Java";
    ob.compareTo(st1, st2);
    st1 = "Java";
    st2 = "JavA";
    ob.compareTo(st1, st2);
  }
}