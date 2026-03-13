import java.util.*;
class notSoSelfDriving {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < n; i++){
      String l = sc.nextLine();
      String[] line = l.split(":");
      float speed = Float.valueOf(line[0]);
      float distance = Float.valueOf(line[1]);
      if (speed >= distance){
        System.out.println("SWERVE");
      }
      else if (speed * 5 >= distance){
        System.out.println("BRAKE");
      }
      else {
        System.out.println("SAFE");
      }
    }
  }
}