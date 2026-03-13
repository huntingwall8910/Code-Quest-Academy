import java.util.*;
import java.util.stream.*;
import java.util.Collections;
class BiggerIsBetter {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      String[] l = sc.nextLine().split(" ");
      List<Integer> nums = new ArrayList<>(Arrays.stream(l).map(Integer::valueOf).toList());
      Collections.sort(nums);
      System.out.println(nums.get(nums.size() - 1));
    }
  }
}