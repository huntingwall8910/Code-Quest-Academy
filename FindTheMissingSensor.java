import java.util.*;
public class FindTheMissingSensor {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = Integer.parseInt(sc.nextLine());
      for (int i = 0; i < n; i++){
        int num = sc.nextInt();
        int max = (num * (num + 1)) / 2;
        int sum = 0;
        for (int j = 1; j < num; j++){
          sum += sc.nextInt();
        }
        System.out.println(max - sum);
      }
      
    }
}