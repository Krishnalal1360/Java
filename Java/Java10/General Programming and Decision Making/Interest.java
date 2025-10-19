public class Interest {
  public static void main(String[] args) {
    double p, r, t, si=0.0d, ci=0.0d;
    p=1000.0d;
    r=10.0d;
    t=2.0d;
    si=(p*r*t)/100.0;
    ci=(p*Math.pow((1.0+(r/100.0)),t))-p;
    System.out.println("Simple Interest = Rs."+si);
    System.out.println("Compound Interest = Rs."+ci);
    System.out.println("Difference between ci and si = Rs."+(ci-si));
  }
}
