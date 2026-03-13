import java.util.*;
class BrickHouse {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      int ones = sc.nextInt();
      int fives = sc.nextInt();
      int total = sc.nextInt();
      if ((total <= ones + fives * 5) && (total % 5 <= ones)){
        System.out.println("true");
      } else {
        System.out.println("false");
      }
    }
  }
}