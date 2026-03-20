import java.util.Scanner;

public class J01009{
    public static long res(int n){
        if(n==0) return 1;
        return res(n-1)*n;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long t=0;
        for(int i=1;i<=n;i++){
            t+=res(i);
        }
        System.out.println(t);
    }
}