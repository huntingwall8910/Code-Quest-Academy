import java.util.*;
public class Recycle {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      for (int i = 0; i < n; i++){
        double alum = sc.nextInt() * 31 * 0.05;
        double plas = sc.nextInt() * 15 * 0.1;
        double gl = (sc.nextInt() / 2) * .2;
        System.out.println("$" + String.format("%.2f",alum + plas + gl));
      }
    }
}