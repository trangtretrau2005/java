import java.util.*;
import java.io.*;

public class J01015{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int test = sc.nextInt();
        
        while(test-- > 0){
            long n = sc.nextLong();
            long x = 0;

            while(n % 2 == 0){
                x = 2;
                n /= 2;
            }

            for(long i = 3; i<=Math.sqrt(n); i += 2){
                while(n % i == 0){
                    x = i;
                    n /= i;
                }
            }

            if(n > 1) x = n;

            System.out.println(x);
        }
    }
}

