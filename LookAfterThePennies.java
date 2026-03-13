import java.util.*;
public class LookAfterThePennies {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      for (int i = 0; i < n; i++){
        int charges = sc.nextInt();
        double res = 0;
        for (int j = 0; j < charges; j++){
          double charge = sc.nextDouble();
          int charged = (int) Math.ceil(charge);
          System.out.println(charged);
          res += charged - charge;
        } 
        System.out.println(String.format("%.2f",res));
      }
    }
}