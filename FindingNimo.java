import java.util.*;
public class FindingNimo {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = Integer.parseInt(sc.nextLine());
      for (int i = 0; i < n; i++){
        String[] l = sc.nextLine().split(" ");
        List<String> words = Arrays.asList(l);
        System.out.println(words.indexOf("Nimo") + 1);
      }
      
    }
}