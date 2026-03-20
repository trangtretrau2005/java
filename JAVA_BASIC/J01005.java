import java.util.*;
import java.io.*;

public class J01005 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n -->0){
            int a = sc.nextInt();
            int b = sc.nextInt();
            int x = 1;
            while(x<a){
                double c = b*Math.sqrt((double)x/a);
                System.out.printf("%.6f ", c);
                x++;
            }
            System.out.println();
        }
    }
}

