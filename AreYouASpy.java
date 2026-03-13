import java.util.*;

class AreYouASpy {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      String[] line = sc.nextLine().split("\\|");
      line[0] = line[0].replaceAll("[^A-Za-z]","");
      line[1] = line[1].replaceAll("[^A-Za-z]","");
      Set<Character> w1 = new HashSet<>();
      Set<Character> w2 = new HashSet<>();
      for (char c : line[0].toCharArray()){
        w1.add(Character.toLowerCase(c));
      }
      for (char c : line[1].toCharArray()){
        w2.add(Character.toLowerCase(c));
      }
      w2.removeAll(w1);
      if (w2.size() > 0){
        System.out.println("You're not a secret agent!");
      } else {
        System.out.println("That's my secret contact!");
      }
    }
  }
}