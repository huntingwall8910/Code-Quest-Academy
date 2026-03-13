import java.util.*;
import java.text.*;
class Apollo13 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    DecimalFormat f = new DecimalFormat("000.00");
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      double a1 = sc.nextDouble();
      a1 = (a1 + 180) % 360;
      double a2 = sc.nextDouble();
      a2 = (a2 + 180) % 360;
      double a3 = sc.nextDouble();
      a3 = (a3 + 180) % 360;
      System.out.print(f.format(a1));
      System.out.print(" ");
      System.out.print(f.format(a2));
      System.out.print(" ");
      System.out.print(f.format(a3));
      System.out.print("\n");
    }
  }
}