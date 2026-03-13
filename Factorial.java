import java.util.*;

public class Factorial {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int nT = Integer.parseInt(sc.nextLine());
      for (int i = 0; i < nT; i++){
        long r = 1;
        int c = sc.nextInt();
        for (int f = 1; f <= c; f++){
          r *= f;
        }
        System.out.println(r);
      }
    }
}