import java.util.*;
class AnimalFarm {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      System.out.println(String.valueOf(sc.nextInt() * 2 + sc.nextInt() * 4 + sc.nextInt() * 4));
    }
  }
}