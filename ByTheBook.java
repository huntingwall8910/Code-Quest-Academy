import java.util.*;
class ByTheBook {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      String[] l = sc.nextLine().split("");
      int sum = 0;
      for (int j = 0; j < l.length - 1; j++){
        sum += Integer.parseInt(l[j]) * (10 - j);
      }
      int multiple = (int) Math.ceil(sum / 11f) * 11;
      String c = l[l.length - 1];
      int check;
      if (c.equals("X")){
        check = 10;
      } else {
        check = Integer.parseInt(c);
      }
      if (multiple - sum == check){
        System.out.println("VALID");
      } else {
        System.out.println("INVALID");
      }
    }
  }
}