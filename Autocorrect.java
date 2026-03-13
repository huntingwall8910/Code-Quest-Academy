import java.util.*;

class Autocorrect {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      String[] l = sc.nextLine().split(" ");
      List<String> dict = new ArrayList<>();
      for (int j = 0; j < Integer.valueOf(l[0]); j++){
        dict.add(sc.nextLine());
      }
      for (int j = 0; j < Integer.valueOf(l[1]); j++){
        int minHamm = Integer.MAX_VALUE;
        String min = "";
        String line = sc.nextLine();
        for (int k = 0; k < dict.size(); k++){
          int curr = 0;
          if (dict.get(k).length() != line.length()){
            continue;
          }
          else {
            for (int m = 0; m < line.length(); m++){
              if (!(dict.get(k).substring(m,m+1).equals(line.substring(m,m+1)))){
                curr++;
              }
            }
          }
          if (curr < minHamm){
            minHamm = curr;
            min = dict.get(k);
          }
        }
        System.out.println(min);
      }
    }
  }
}