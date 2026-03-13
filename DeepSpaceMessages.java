import java.util.*;

public class DeepSpaceMessages {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = Integer.parseInt(sc.nextLine());
      String[] letters = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};
      for (int i = 0; i < n; i++){
        String[] l = sc.nextLine().replaceAll("[a-zA-Z]", ",").split(",");
        for (int j = 0; j < l.length; j++){
          if (l[j].equals("")) continue;
          System.out.print(letters[Integer.valueOf(l[j]) - 1].toLowerCase());
        }
        System.out.print("\n");
      }
    }
}