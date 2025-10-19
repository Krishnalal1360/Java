import java.lang.StringBuffer;

public class Additional_StringBuffer_Methods{

  public void appendCodePoint(StringBuffer sb, int unicode){
    System.out.println("\nAppendCodePoint");
    System.out.println("sb="+sb);
    sb.appendCodePoint(unicode);
    System.out.println("sb="+sb);
  }

  public void codePointAt(StringBuffer sb, int index){
    int unicode;
    System.out.println("\nCodePointAt");
    System.out.println("sb="+sb);
    unicode = sb.codePointAt(index);
    System.out.println("unicode="+unicode);
  }

  public void codePointBefore(StringBuffer sb, int index){
    int unicode;
    System.out.println("\nCodePointBefore");
    System.out.println("sb="+sb);
    unicode = sb.codePointBefore(index);
    System.out.println("unicode="+unicode);
  }

  public void codePointCount(StringBuffer sb, int start_index, int end_index){
    int count;
    System.out.println("\nCodePointCount");
    System.out.println("sb="+sb);
    count = sb.codePointCount(start_index, end_index);
    System.out.println("count="+count);
  }

  public void indexOf(StringBuffer sb, String st){
    int index;
    System.out.println("\nIndexOf");
    System.out.println("sb="+sb);
    index = sb.indexOf(st);
    System.out.println("index="+index);
  }

  public void indexOf(StringBuffer sb, String st, int index){
    int index1;
    System.out.println("\nIndexOf");
    System.out.println("sb="+sb);
    index1 = sb.indexOf(st, index);
    System.out.println("index="+index1);
  }

  public void lastIndexOf(StringBuffer sb, String st){
    int index;
    System.out.println("\nLastIndexOf");
    System.out.println("sb="+sb);
    index = sb.indexOf(st);
    System.out.println("index="+index);
  }

  public void lastIndexOf(StringBuffer sb, String st, int index){
    int index1;
    System.out.println("\nLastIndexOf");
    System.out.println("sb="+sb);
    index1 = sb.indexOf(st, index);
    System.out.println("index="+index1);
  }

  public void subSequence(StringBuffer sb, int start_Index, int end_Index){
    CharSequence cs;
    System.out.println("\nCharSequence");
    cs = sb.subSequence(start_Index, end_Index);
    System.out.println("cs="+cs);
  }
  
  public static void main(String[] args){
    int unicode, index, start_Index, end_Index;
    String st;
    StringBuffer sb = new StringBuffer("Jav");
    Additional_StringBuffer_Methods ob = new Additional_StringBuffer_Methods();
    unicode = 97;
    ob.appendCodePoint(sb, unicode);
    index = sb.length()-1;
    ob.codePointAt(sb, index);
    index = 2;
    ob.codePointBefore(sb, index);
    start_Index = 0;
    end_Index = sb.length();
    ob.codePointCount(sb, start_Index, end_Index);
    st = "a";
    ob.indexOf(sb, st);
    st = "ava";
    ob.indexOf(sb, st);
    index = 1;
    st = "a";
    ob.indexOf(sb, st, index);
    index = 2;
    st = "a";
    ob.indexOf(sb, st, index);
    st = "a";
    ob.lastIndexOf(sb, st);
    st = "ava";
    ob.lastIndexOf(sb, st);
    index = 0;
    st = "a";
    ob.lastIndexOf(sb, st, index);
    index = 1;
    st = "a";
    ob.lastIndexOf(sb, st, index);
    start_Index = 0;
    end_Index = sb.length();
    ob.subSequence(sb, start_Index, end_Index);
  }
}