import java.lang.String;

public class Character_Extraction{
  
  public void charAt(String st, int index){
    System.out.println("String: "+st);
    System.out.println("Character: "+st.charAt(index));
  }

  public void getChars(String st, int startIndex, int endIndex, char ar[], int position){
    for(char i: ar){
      System.out.print(i+" ");
    }
    System.out.println();
    st.getChars(startIndex, endIndex, ar, position);
    for(char i: ar){
      System.out.print(i+" ");
    }
    System.out.println();
  }

  public void toCharArray(String st){
    char ar[] = st.toCharArray();
    for(char i: ar){
      System.out.print(i+" ");
    }
    System.out.println();
  }

  public static void main(String[] args){
    String st = "JavaScript";
    int index = 4;
    char ar[] = {'A', 'B', 'C', 'D', 'E'};
    int ind1, ind2, ind3;
    Character_Extraction ob = new Character_Extraction();
    ob.charAt(st, index);
    ind1 = 0;
    ind2 = 4;
    ind3 = 0;
    ob.getChars(st, ind1, ind2, ar, ind3);
    ob.toCharArray(st);
  }
}
