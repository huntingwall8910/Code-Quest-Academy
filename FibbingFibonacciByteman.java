import java.util.*;

public class FibbingFibonacciByteman {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int nT = Integer.parseInt(sc.nextLine());
      for (int i = 0; i < nT; i++){
        int a = 0;
        int b = 1;
        int val = sc.nextInt();
        while (a < val){
          int temp = a;
          a = b;
          b = temp + b;
        }
        if (a == val){
          System.out.println("TRUE");
        } else {
          System.out.println("FALSE");
        }
      }
    }

}