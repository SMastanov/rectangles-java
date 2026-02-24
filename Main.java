
import java.util.*;



public class Main {

   public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);

       long n = sc.nextLong();



       long ans = 0;

       for (long a = 1; a * a <= n; a++) {

           ans += (n / a) - a + 1;

       }



       System.out.println(ans);

   }

}
