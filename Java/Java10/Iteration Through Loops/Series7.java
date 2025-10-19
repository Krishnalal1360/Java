public class Series7 {
  public static void main(String[] args) {
    short s1=0, s2=0, c1=1, c2=-3;
    for(short i=1;i<=10;i++){
      if(i%2!=0){
        s1=(short)c1;
        System.out.print(s1+"\t");
        c1=(short)(c1+4);
      }else{
        s2=(short)c2;
        System.out.print(s2+"\t");
        c2=(short)(c2-4);
      }
    }
  }
}
