import java.util.*;
public class FlowerPower {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = Integer.parseInt(sc.nextLine());
      for (int i = 0; i < n; i++){
        int num = sc.nextInt();
        String base9 = Integer.toString(num,9);
        String line = "";
        for (int j = 0; j < base9.length(); j++){
          String curr = base9.substring(j,j+1);
          if (curr.equals("0")){
            line = line + "    ";
          } else if (curr.equals("1")){
            line = line + "\\  ";
          } else if (curr.equals("2")){
            line = line + "\\| ";
          } else {
            line = line + "\\|/";
          }
          line = line + " ";
        }
        System.out.println(line.stripTrailing());
        line = "";
        for (int j = 0; j < base9.length(); j++){
          String curr = base9.substring(j,j+1);
          if (Integer.parseInt(curr) < 4){
            line = line + " * ";
          } else if (Integer.parseInt(curr) < 8){
            line = line + " *-";
          } else {
            line = line + "-*-";
          }
          line = line + " ";
        }
        System.out.println(line.stripTrailing());
        line = "";
        for (int j = 0; j < base9.length(); j++){
          String curr = base9.substring(j,j+1);
          if (curr.equals("5")){
            line = line + "  \\";
          } else if (curr.equals("6")){
            line = line + " |\\";
          } else if (curr.equals("7") || curr.equals("8")){
            line = line + "/|\\";
          } else {
            line = line + " ";
            line = line + " ";
            line = line + " ";
          }
          line = line + " ";
        }
        System.out.println(line.stripTrailing());
      }
    }
}