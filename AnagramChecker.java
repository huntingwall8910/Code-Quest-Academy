import java.util.*;
class AnagramChecker {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      Map<String,Integer> freq = new HashMap<>(); 
      String l = sc.nextLine();
      String[] words = l.split("\\|");
      if (words[0].equals(words[1])){
        System.out.println(l + " = NOT AN ANAGRAM");
        continue;
      }
      char[] w1 = words[0].toCharArray();
      Arrays.sort(w1);
      char[] w2 = words[1].toCharArray();
      Arrays.sort(w2);
      if (Arrays.equals(w1,w2)){
       System.out.println(l + " = ANAGRAM");
      }
      else {
        System.out.println(l + " = NOT AN ANAGRAM");
      }
    }
  }
}