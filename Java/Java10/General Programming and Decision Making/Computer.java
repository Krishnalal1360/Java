public class Computer {
  public static void main(String[] args) {
    double d1=0.15d, d2=0.10d, p1, p2, laptop, printer;
    p1=1500.0d;
    p2=1000.0d;
    laptop=p1-(p1*d1);
    printer=p2-(p2*d2);
    System.out.println("Laptop = Rs."+laptop);
    System.out.println("Printer = Rs."+printer);
  }
}
