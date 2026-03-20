import java.util.Scanner;

public class J01011{
    public static int gcd(int x, int y){
        if(y==0) return x;
        return gcd(y,x%y);
    }
    public static long lcm(int x,int y, int gcd){
        return (long)x*y/gcd;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T= sc.nextInt();
        while(T-->0){
            int x = sc.nextInt();
            int y =sc.nextInt();
            int tmp = gcd(x,y);
            System.out.println(+lcm(x,y,tmp)+" "+tmp);
        }
    }
}