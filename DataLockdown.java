import java.util.*;

public class DataLockdown {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = Integer.parseInt(sc.nextLine());
      for (int i = 0; i < n; i++){
        int reqs = Integer.parseInt(sc.nextLine());
        for (int j = 0; j < reqs; j++){
          String[] l = sc.nextLine().split(" ");
          if (l[0].endsWith(".lmco.com")){
            continue;
          }
          if (Integer.valueOf(l[1]) > 1000){
            System.out.println(l[0] + " " + l[1]);
          }
        }
      }
    }
}