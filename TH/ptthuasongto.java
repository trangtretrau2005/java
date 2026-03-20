import java.util.*;
public class ptthuasongto {
    public static void Analysis(int n) {
        int count = 0;
        int selected = -1;
        while (n % 2 == 0) {
             count++;
             selected = 2;
             n /=2;
        }
        if (count != 0) {
            System.out.print(selected + "(" + count + ") ");
            count = 0;
            selected = -1;
        }
        for (int i = 3; i <= n; i += 2) {
            while (n % i == 0) {
                count++;
                selected = i;
                n /= i;
            }
            if (count != 0) {
                System.out.print(selected + "(" + count + ") ");
                count = 0;
                selected = -1;
            }
        }
        System.out.println("");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        for (int i = 1; i <= t; i++) {
            int n = sc.nextInt();
            System.out.print("Test " + i + ": ");
            Analysis(n);
        }
    } 
}
