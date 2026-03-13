import java.util.*;
class CalculatOr {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      double first = Double.parseDouble(sc.next());
      String op = sc.next();
      double second = Double.parseDouble(sc.next());
      if (op.equals("+")){
        System.out.print(String.format("%.1f",first + second));
        System.out.print(" ");
        System.out.print(String.format("%.1f",second + first));
      } else if (op.equals("-")){
        System.out.print(String.format("%.1f",first - second));
        System.out.print(" ");
        System.out.print(String.format("%.1f",second - first));
      } else if (op.equals("*")){
        System.out.print(String.format("%.1f",first * second));
        System.out.print(" ");
        System.out.print(String.format("%.1f",second * first));
      } else if (op.equals("/")){
        System.out.print(String.format("%.1f",first / second));
        System.out.print(" ");
        System.out.print(String.format("%.1f",second / first));
      } 
      System.out.print("\n");
    }
  }
}