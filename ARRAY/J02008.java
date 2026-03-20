import java.util.*;

public class J02008{
    public static long gcd(long a,long b){
        if(b==0) return a;
        else return gcd(b,a%b);
    }
    public static long lcm(long a,long b){
        return a*b/gcd(a,b);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T= sc.nextInt();
        while(T-->0){
        int x = sc.nextInt();
        long res=1;
        for(int i=1;i<=x;i++){
            res=lcm(res,i);
        }
        System.out.println(res);
        }
    }
}
