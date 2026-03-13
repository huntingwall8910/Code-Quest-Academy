import java.util.*;

class BatterUp {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      String[] l = sc.nextLine().split(":");
      String[] bats = l[1].split(",");
      int sum = 0;
      int nBats = bats.length;
      for (int j = 0; j < bats.length; j++){
        if (bats[j].substring(0,1).equals("K")){
          continue;
        } else if (bats[j].substring(0,1).equals("B")){
          nBats--;
        }
        else if (bats[j].substring(0,1).equals("H")){
          sum += 4;
        }else {
          sum += Integer.parseInt(bats[j].substring(0,1));
        }
      }
      if (nBats == 0){
        System.out.println(l[0] + "=" + "0.000");
        continue;
      }
      double slg = (double) sum / nBats;
      System.out.println(l[0] + "=" + String.format("%.3f",slg));
    }
  }
}