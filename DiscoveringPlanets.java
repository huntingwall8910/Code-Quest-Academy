import java.util.*;

public class DiscoveringPlanets {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = Integer.parseInt(sc.nextLine());
      for (int i = 0; i < n; i++){
        double temp = sc.nextDouble();
        boolean water = Boolean.parseBoolean(sc.next());
        boolean mag = Boolean.parseBoolean(sc.next());
        double ecc = sc.nextDouble();
        if (temp > 100){
          System.out.println("The planet is too hot.");
        } else if (temp < 0){
          System.out.println("The planet is too cold.");
        } else if (!water){
          System.out.println("The planet has no water.");
        } else if (!mag){
          System.out.println("The planet has no magnetic field.");
        } else if (ecc > 0.6){
          System.out.println("The planet's orbit is not ideal.");
        } else {
          System.out.println("The planet is habitable.");
        }
      }
    }
}