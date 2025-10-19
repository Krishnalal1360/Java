import java.lang.String;

public class Additional_String_Methods{

  public void codePointAt(String st){
    System.out.println("\nCodePointAt");
    System.out.println("st="+st);
    for(int i=0;i<st.length();i++){
      System.out.println("Character "+st.charAt(i)+" Unicode value: "+st.codePointAt(i));
    }
    //System.out.println(st.codePointAt(st.length()));
  }

  public void codePointBefore(String st){
    System.out.println("\nCodePointBefore");
    System.out.println("st="+st);
    for(int i=1;i<=st.length();i++){
      System.out.println("Character "+st.charAt(i-1)+" Unicode value: "+st.codePointBefore(i));
    }
  }

  public void codePointCount(String st){
    int start_Index, end_Index, numberOfCodePoints;
    System.out.println("\nCodePointCount");
    System.out.println("st="+st);
    start_Index = 0;
    end_Index = st.length();
    numberOfCodePoints = st.codePointCount(start_Index, end_Index);
    System.out.println("numberOfCodePoints="+numberOfCodePoints);
  }

  public void contains(String st1, String st2){
    boolean result = false;
    System.out.println("\nContains");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    result = st1.contains(st2);
    System.out.println("result="+result);
  }

  public void contentEquals(String st1, String st2){
    boolean result = false;
    System.out.println("\nContentEquals");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    result = st1.contentEquals(st2);
    System.out.println("result="+result);
  }

  public void isEmpty(String st){
    boolean result = false;
    System.out.println("\nIsEmpty");
    System.out.println("st="+st);
    result = st.isEmpty();
    System.out.println("result="+result);
  }

  public void matches(String st1, String st2){
    boolean result = false;
    System.out.println("\nMatches");
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    result = st1.matches(st2);
    System.out.println("result="+result);
  }

  public void replaceFirst(String st, String st1, String st2){
    System.out.println("\nReplaceFirst");
    System.out.println("st="+st);
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    st = st.replaceFirst(st1, st2);
    System.out.println("st="+st);
  }

  public void replaceAll(String st, String st1, String st2){
    System.out.println("\nReplaceAll");
    System.out.println("st="+st);
    System.out.println("st1="+st1);
    System.out.println("st2="+st2);
    st = st.replaceAll(st1, st2);
    System.out.println("st="+st);
  }

  public void split(String st, String st1){
    System.out.println("\nSplit");
    System.out.println("st="+st);
    System.out.println("st1="+st1);
    String ar[] = st.split(st1);
    System.out.println("Array:");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
  }

  public void split(String st, String st1, int numberOfSplits){
    System.out.println("\nSplit");
    System.out.println("st="+st);
    System.out.println("st1="+st1);
    System.out.println("numberOfSplits="+numberOfSplits);
    String ar[] = st.split(st1, numberOfSplits);
    System.out.println("Array:");
    for(int i=0;i<ar.length;i++){
      System.out.println("ar["+i+"]="+ar[i]);
    }
  }

  public void charArrayToString(char ar[]){
    System.out.println("\nCharArrayToString");
    System.out.println("Char Array: ");
    for(char i: ar){
      System.out.print(i+" ");
    }
    System.out.println();
    String st = String.valueOf(ar);
    System.out.println("st="+st);
  }

  public void stringArrayToString(String arr[]){
    System.out.println("\nStringArrayToString");
    System.out.println("String Array: ");
    for(String i: arr){
      System.out.print(i+" ");
    }
    System.out.println();
    //String st = String.valueOf(arr);
    String st = String.join("", arr);
    System.out.println("st="+st);
  }

  public void subSequence(String st, int begin_index, int end_index){
    CharSequence ch;
    System.out.println("\nSubSequence");
    System.out.println("st="+st);
    System.out.println("begin_index="+begin_index);
    System.out.println("end_index="+end_index);
    ch = st.subSequence(begin_index, end_index);
    System.out.println("ch="+ch);
  }

  public static void main(String[] args){
    String st = "Java", st1 = "JavaScript", st2 = "Script";
    int numberOfSplits, start_Index, end_Index;
    Additional_String_Methods ob = new Additional_String_Methods();
    ob.codePointAt(st);
    ob.codePointBefore(st);
    ob.codePointCount(st);
    ob.contains(st1, st2);
    st2 = "Swift";
    ob.contains(st1, st2);
    ob.contentEquals(st1, st2);
    st2 = "Java";
    ob.contentEquals(st1, st2);
    st2 = "JavaScript";
    ob.contentEquals(st1, st2);
    ob.isEmpty(st);
    st = "";
    ob.isEmpty(st);
    st1 = "JavaScript";
    st2 = "Java";
    ob.matches(st1, st2);
    st2 = "JavaScript";
    ob.matches(st1, st2);
    st = "Java";
    st1 = "a";
    st2 = "o";
    ob.replaceFirst(st, st1, st2);
    st = "Java";
    st1 = "a";
    st2 = "o";
    ob.replaceAll(st, st1, st2);
    st = "malayalam";
    st1 = "a";
    ob.split(st, st1);
    st1 = "y";
    ob.split(st, st1);
    st1 = "ala";
    ob.split(st, st1);
    st = "malayalam";
    st1 = "a";
    numberOfSplits = 2;
    ob.split(st, st1, numberOfSplits);
    numberOfSplits = 3;
    ob.split(st, st1, numberOfSplits);
    numberOfSplits = 4;
    ob.split(st, st1, numberOfSplits);
    numberOfSplits = 5;
    ob.split(st, st1, numberOfSplits);
    numberOfSplits = 6;
    ob.split(st, st1, numberOfSplits);
    numberOfSplits = 0;
    ob.split(st, st1, numberOfSplits);
    numberOfSplits = -1;
    ob.split(st, st1, numberOfSplits);
    st = "JavaScript";
    start_Index = 0;
    end_Index = 4;
    ob.subSequence(st, start_Index, end_Index);
    char ar[] = {'J', 'a', 'v', 'a'};
    String arr[] = {"Java", "Script"};
    ob.charArrayToString(ar);
    ob.stringArrayToString(arr);
  }
}