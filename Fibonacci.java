import java.util.*;
import java.math.*;
public class Fibonacci {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int nT = Integer.parseInt(sc.nextLine());
      for (int i = 0; i < nT; i++){
        int pos = sc.nextInt();
        List<BigInteger> fib = new ArrayList<>();
        fib.add(BigInteger.valueOf((long) 0));
        fib.add(BigInteger.valueOf((long) 1));
        while (fib.size() < pos){
          fib.add(fib.get(fib.size() - 1).add(fib.get(fib.size() - 2)));
        }
        System.out.println(String.valueOf(pos) + " = " + String.valueOf(fib.get(pos - 1)));
      }
    }

}