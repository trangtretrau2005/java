import java.util.*;

public class ptbacnhat {
    public static void resovel(Double a, Double b) {
        if (a == 0 && b != 0) {
            System.out.println("VN");
        } else if (a == 0 && b == 0) {
            System.out.println("VSN");
        } else {
            Double res = -b / a;
            System.out.printf("%.2f", res);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Double a = sc.nextDouble();
        Double b = sc.nextDouble();
        resovel(a, b);
    }
}
