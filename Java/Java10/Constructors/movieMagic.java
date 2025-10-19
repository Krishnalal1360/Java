import java.util.Scanner;

public class movieMagic {

  private int y;
  private String t;
  private float r;

  private movieMagic(){
    this.y = 0;
    this.t = "";
    this.r = 0.0f;
  }

  private void accept(){
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.println("\nEnter movie title: ");
    t = sc.nextLine();
    System.out.println("Enter year of movie release: ");
    y = sc.nextInt();
    System.out.println("Enter rating (0-5): ");
    r = sc.nextFloat();
  }

  private void display(){
    System.out.println("\nMovie title: "+t);
    System.out.println("Year of release: "+y);
    if(r <= 2.0){
      System.out.println("Rating: Flop");
    }else if((r > 2.0) && (r <= 3.4)){
      System.out.println("Rating: Semi-Hit");
    }else if((r > 3.4) && (r <= 4.5)){
      System.out.println("Rating: Hit");
    }else if((r > 4.5) && (r <= 5.0)){
      System.out.println("Rating: Super-Hit");
    }else{
      System.out.println("Invalid rating!");
    }
  }

  public static void main(String[] args) {

    movieMagic ob1 = new movieMagic();
    ob1.accept();
    ob1.display();

    movieMagic ob2 = new movieMagic();
    ob2.accept();
    ob2.display();

    movieMagic ob3 = new movieMagic();
    ob3.accept();
    ob3.display();

    movieMagic ob4 = new movieMagic();
    ob4.accept();
    ob4.display();
  }
}