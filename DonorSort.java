import java.util.*;

public class DonorSort {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = Integer.parseInt(sc.nextLine());
      for (int i = 0; i < n; i++){
        String[] f = sc.nextLine().split(",");
        String[] s = sc.nextLine().split(",");
        Set<String> first = new TreeSet<>();
        Set<String> second = new TreeSet<>();
        Collections.addAll(first,f);
        Collections.addAll(second,s);
        Set<String> copy1 = new TreeSet<>();
        copy1.addAll(first);
        copy1.removeAll(second);
        System.out.println(String.join(",",copy1));
        Set<String> copy2 = new TreeSet<>();
        copy2.addAll(first);
        copy2.retainAll(second);
        System.out.println(String.join(",",copy2));
        second.removeAll(first);
        System.out.println(String.join(",",second));
        
      }
    }
}