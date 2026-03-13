import java.util.*;
public class FlexTime {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = Integer.parseInt(sc.nextLine());
      for (int i = 0; i < n; i++){
        int num = sc.nextInt();
        int sum = 0;
        for (int j = 0; j < num; j++){
          sum += sc.nextInt();
          sum += sc.nextInt();
          sum += sc.nextInt();
          sum += sc.nextInt();
          sum += sc.nextInt();
          sum += sc.nextInt();
          sum += sc.nextInt();
        }
        System.out.println(sum - 40);
      }
      
    }
}