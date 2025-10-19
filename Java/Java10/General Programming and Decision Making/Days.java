public class Days {
  public static void main(String[] args) {
    int total_days=799, years, months, left_days;
    years=total_days/366;
    months=(total_days%366)/30;
    left_days=(total_days%366)%30;
    System.out.println("Number of years = "+years);
    System.out.println("Number of months = "+months);
    System.out.println("Number of days = "+left_days);
  }
}
