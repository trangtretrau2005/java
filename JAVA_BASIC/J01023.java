import java.util.*;

public class J01023 {

    static long[] f = new long[93];

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        f[1] = 1;
        f[2] = 1;

        for(int i = 3; i <= 92; i++){
            f[i] = f[i-1] + f[i-2];
        }

        int test = sc.nextInt();

        while(test-- > 0){

            int n = sc.nextInt();
            long k = sc.nextLong();

            while(n != 1 && n != 2){

                if(k > f[n-2]){
                    k = k - f[n-2];
                    n = n - 1;
                } 
                else{
                    n = n - 2;
                }
            }

            if(n == 1) System.out.println(0);
            else System.out.println(1);
        }
    }
}