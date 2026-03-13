import java.util.*;
class Addiply {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      int n1 = sc.nextInt();
      int n2 = sc.nextInt();
      System.out.println(String.valueOf(n1 + n2) + " " + String.valueOf(n1 * n2));
    }
  }
}