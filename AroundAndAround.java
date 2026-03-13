import java.util.*;

class AroundAndAround {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      double dist = sc.nextInt() * 2 * Math.PI + 40075;
      dist = Math.round(dist * 10) / 10.0;
      System.out.println(String.valueOf(dist));
    }
  }
}