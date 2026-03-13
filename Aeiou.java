import java.util.*;
class Aeiou {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      int res = 0;
      String s = sc.nextLine();
      for (int j = 0; j < s.length(); j++){
        if (String.valueOf(s.charAt(j)).matches("[aeiou]")){
          res++;
        }
      }
      System.out.println(res);
    }
  }
}