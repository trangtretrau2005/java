import java.util.*;
import java.io.*;

public class J01025 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();
        int x3 = sc.nextInt();
        int y3 = sc.nextInt();
        int x4 = sc.nextInt();
        int y4 = sc.nextInt();
        int a = Math.min(x1,x3);
        int b = Math.max(x2,x4);
        int c = Math.min(y1,y3);
        int d = Math.max(y2,y4);
        int kq = Math.max(b-a, d-c);
        System.out.println(kq*kq);
        
}
}
