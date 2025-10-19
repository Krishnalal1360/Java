public class For_Loop {
  public static void main(String[] args) {
    //Omitting expressions
    int i=1;
    for(;i<=10;){
      System.out.print(i+" ");
      i=i+1;
    }
    //Including expressions
    System.out.println();
    for(int x=1,y=10;x<=y;x++,y--){
      System.out.println("x="+x+",y="+y);
    }
    //Null Loop or Body Less Loop
    for(i=1;i<=10;i++);
    //Infinite Loop or Endless Loop
    /*for(i=1;i<=10;){
      System.out.print(i+" ");
    }*/
    //Nested Loop
    for(i=1;i<=5;i++){
      for(int j=1;j<=i;j++){
        System.out.print(j);
      }
      System.out.println();
    }
  }
}
