import java.lang.StringBuffer;
import java.lang.String;

public class StringBuffer_Methods {
  
  public StringBuffer sb;

  public void length(StringBuffer sb){
    System.out.println("\nLength");
    System.out.println("sb="+sb);
    System.out.println("sb.length="+sb.length());
  }

  public void capacity(StringBuffer sb){
    System.out.println("\nCapacity");
    System.out.println("sb="+sb);
    System.out.println("sb.capacity="+sb.capacity());
  }

  public void ensureCapacity(StringBuffer sb, int minimumCapacity){
    System.out.println("\nEnsureCapacity");
    System.out.println("sb="+sb);
    System.out.println("sb.capacity="+sb.capacity());
    sb.ensureCapacity(minimumCapacity);
    System.out.println("sb.capacity="+sb.capacity());
  }

  public void setLength(StringBuffer sb, int newLength){
    System.out.println("\nSetLength");
    System.out.println("sb="+sb);
    System.out.println("sb.length="+sb.length());
    System.out.println("sb.capacity="+sb.capacity());
    sb.setLength(newLength);
    System.out.println("sb.length="+sb.length());
    System.out.println("sb.capacity="+sb.capacity());
    System.out.println("sb="+sb);
  }

  public void charAt(StringBuffer sb, int index){
    System.out.println("\nCharAt");
    System.out.println("sb="+sb);
    System.out.println("sb.charAt("+index+")="+sb.charAt(index));
  }

  public void setCharAt(StringBuffer sb, int index, char new_char){
    System.out.println("\nSetCharAt");
    System.out.println("sb="+sb);
    sb.setCharAt(index, new_char);
    System.out.println("sb="+sb);
  }

  public void getChars(StringBuffer sb, int start_index, int end_index, char ar[], int target_index){
    System.out.println("\nGetChars");
    System.out.println("sb="+sb);
    System.out.println("Char Array: ");
    for(char i: ar){
      System.out.print(i+" ");
    }
    System.out.println();
    sb.getChars(start_index, end_index, ar, target_index);
    System.out.println("Char Array: ");
    for(char i: ar){
      System.out.print(i+" ");
    }
    System.out.println();
    String st = String.valueOf(ar);
    System.out.println("st="+st);
  }

  public void append(StringBuffer sb, String st){
    System.out.println("\nAppend");
    System.out.println("sb="+sb);
    System.out.println("st="+st);
    sb.append(st);
    System.out.println("sb="+sb);
  }

  public void insert(StringBuffer sb, String st, int index){
    System.out.println("\nInsert");
    System.out.println("sb="+sb);
    System.out.println("st="+st);
    sb.insert(index, st);
    System.out.println("sb="+sb);
  }

  public void reverse(StringBuffer sb){
    System.out.println("\nReverse");
    System.out.println("sb="+sb);
    sb.reverse();
    System.out.println("sb="+sb);
  }

  public void delete(StringBuffer sb, int start_index, int end_index){
    System.out.println("\nDelete");
    System.out.println("sb="+sb);
    sb.delete(start_index, end_index);
    System.out.println("sb="+sb);
  }

  public void deleteCharAt(StringBuffer sb, int index){
    System.out.println("\nDeleteCharAt");
    System.out.println("sb="+sb);
    sb.deleteCharAt(index);
    System.out.println("sb="+sb);
  }

  public void replace(StringBuffer sb, String st, int start_index, int end_index){
    System.out.println("\nReplace");
    System.out.println("sb="+sb);
    sb.replace(start_index, end_index, st);
    System.out.println("sb="+sb);
  }

  public void substring(StringBuffer sb, int start_Index, int end_Index){
    System.out.println("\nSubstring");
    System.out.println("sb="+sb);
    String st = sb.substring(start_Index, end_Index);
    System.out.println("st="+st);
  }

  public static void main(String[] args){
    int minimumCapacity, newLength, index, start_index, end_index, target_index;
    char new_char;
    String st="";
    StringBuffer sb = new StringBuffer("Buffer");
    StringBuffer_Methods ob = new StringBuffer_Methods();
    ob.length(sb);
    ob.capacity(sb);
    minimumCapacity = 10;
    ob.ensureCapacity(sb, minimumCapacity);
    minimumCapacity = 50;
    ob.ensureCapacity(sb, minimumCapacity);
    StringBuffer sb1 = new StringBuffer("Java");
    newLength = 10;
    ob.setLength(sb1, newLength);
    StringBuffer sb2 = new StringBuffer("Java");
    newLength = 2;
    ob.setLength(sb2, newLength);
    StringBuffer sb3 = new StringBuffer("malayalam");
    index = 4;
    ob.charAt(sb3, index);
    index = sb3.length()-1;
    ob.charAt(sb3, index);
    index = sb3.length()-1;
    new_char = 'M';
    ob.setCharAt(sb3, index, new_char);
    char ar[] = {'A', 'B', 'C', 'D', 'E'};
    start_index = 0;
    end_index = 4;
    target_index = 0;
    ob.getChars(sb3, start_index, end_index, ar, target_index);
    StringBuffer sb4 = new StringBuffer("Java");
    st = "Script";
    ob.append(sb4, st);
    st = "TypeScript and ";
    index = 0;
    ob.insert(sb4, st, index);
    //st = " are scripting programming languages";
    //index = sb4.length()-1;
    //ob.insert(sb4, st, index);
    ob.reverse(sb4);
    ob.reverse(sb4);
    start_index = 0;
    end_index = 15;
    ob.delete(sb4, start_index, end_index);
    index = 4;
    ob.deleteCharAt(sb4, index);
    st = "";
    start_index = 4;
    end_index = sb4.length();
    ob.replace(sb4, st, start_index, end_index);
    start_index = 1;
    end_index = sb4.length();
    ob.substring(sb4, start_index, end_index);
  }
}