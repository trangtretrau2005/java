import java.util.*;

public class J01007 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {

            long a = sc.nextLong();

            if (a == 0 || a == 1) {
                System.out.println("YES");
                continue;
            }

            long f1 = 0, f2 = 1;
            boolean ok = false;

            while (f2 <= a) {
                if (f2 == a) {
                    ok = true;
                    break;
                }
                long f3 = f1 + f2;
                f1 = f2;
                f2 = f3;
            }

            System.out.println(ok ? "YES" : "NO");
        }
    }
}