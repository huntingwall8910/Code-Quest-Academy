import java.util.*;
class CaughtSpeeding {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      int speed = sc.nextInt();
      String birthday = sc.next();
      if (birthday.equals("true")){
        speed -= 5;
      }
      if (speed >= 81){
        System.out.println("big ticket");
      } else if (speed >= 61){
        System.out.println("small ticket");
      } else {
        System.out.println("no ticket");
      }
    }
  }
}