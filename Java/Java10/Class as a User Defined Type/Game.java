import java.util.Scanner;
import java.lang.String;
import java.lang.Math;
public class Game {

  private String n="";
  private int times=0, score=0;

  private void input(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter player name: ");
    n = sc.nextLine();
  }

  private void compute(){
    int sum=0;
    while(true){
      if(sum == 20){
        break;
      }
      score = (int)((Math.random()*6)+1);
      sum = sum+score;
      times = times+1;
    }
  }

  private void result(Game ob1, Game ob2){
    if(ob1.times > ob2.times){
      System.out.println(ob1.n+" won the game!");
    }
    else if(ob1.times < ob2.times){
      System.out.println(ob2.n+" won the game!");
    }
    else{
      System.out.println("Game tied!");
    }
  }

  public static void main(String[] args) {
    Game ob1 = new Game();
    ob1.input();
    ob1.compute();
    Game ob2 = new Game();
    ob2.input();
    ob2.compute();
    ob1.result(ob1, ob2);
    //ob2.result(ob1, ob2);

    Game ob3 = new Game();
    ob3.input();
    ob3.compute();
    Game ob4 = new Game();
    ob4.input();
    ob4.compute();
    //ob3.result(ob3, ob4);
    ob4.result(ob3, ob4);
  }
}