import java.util.*;

public class EasterSunday {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int nT = Integer.parseInt(sc.nextLine());
      for (int i = 0; i < nT; i++){
        int year = sc.nextInt();
        int a = year % 19;
        int b = year % 4;
        int c = year % 7;
        int k = year / 100;
        int p = (13 + 8 * k) / 25;
        int q = k / 4;
        int m = (15 - p + k - q) % 30;
        int n = (4 + k - q) % 7;
        int d = (19 * a + m) % 30;
        int e = (2 * b + 4 * c + 6 * d + n) % 7;
        int f = (11 * m + 11) % 30;
        System.out.print(String.valueOf(year) + "/");
        int date = 22 + d + e;
        if (date > 31){
          System.out.print("04/");
          date -= 31;
        } else {
          System.out.print("03/");
        }
        if ((d == 28) && (e == 6) & (f<19)){
          System.out.print("18");
        } else if (d == 29 && e == 6){
          System.out.print("19");
        } else {
          System.out.print(String.format("%02d",date));
        }
        System.out.print("\n");
      }
    }
}