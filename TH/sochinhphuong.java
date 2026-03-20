import java.util.*;

public class sochinhphuong {
    public static String chinhphuong(long n) {
        long k = (long) Math.sqrt(n);
        if (k * k == n) {
            return "YES";
        } else return "NO";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextInt();
            System.out.println(chinhphuong(n));
        }
    }
}
