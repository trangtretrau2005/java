import java.util.*;
public class tongphanso {
    public static long gdc(long a, long b) {
        while (b != 0) {
            long r = a % b;
            a = b;
            b = r;
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long d = sc.nextLong();
        long tu = a * d + b * c;
        long mau = b * d;
        long g = gdc(tu, mau);
        tu = tu / g; 
        mau = mau / g;
        System.out.println(tu + "/" + mau);
    }
}
