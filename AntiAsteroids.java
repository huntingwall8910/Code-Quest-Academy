import java.util.*;
import java.util.stream.*;
import java.util.Comparator;

class AntiAsteroids {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      int asteroids = Integer.parseInt(sc.nextLine());
      Map<String,Double> distances = new HashMap<>();
      for (int j = 0; j < asteroids; j++){
        String l = sc.nextLine();
        List<Integer> temp = Arrays.stream(l.split(" ")).map(Integer::valueOf).collect(Collectors.toList());
        distances.put(l,Math.hypot(temp.get(0),temp.get(1)));
      }
      List<String> sorted = distances.entrySet().stream().sorted(Map.Entry.comparingByValue()).map(Map.Entry::getKey).collect(Collectors.toList());
      for (String s : sorted){
        System.out.println(s);
      }
    }
  }
}