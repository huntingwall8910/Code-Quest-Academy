import java.util.*;
public class FileExtensions {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = Integer.parseInt(sc.nextLine());
      Map<String,Integer> freq = new HashMap<>();
      Set<String> order = new LinkedHashSet<>();
      for (int i = 0; i < n; i++){
        String[] l = sc.nextLine().split("\\.");
        order.add(l[1]);
        freq.put(l[1],freq.getOrDefault(l[1],0) + 1);
      }
      for (String s : order){
        System.out.print(s + " ");
        System.out.print(freq.get(s));
        System.out.print("\n");
      }
    }
}