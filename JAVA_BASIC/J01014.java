import java.util.Scanner;


public class J01014{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T= sc.nextInt();
        long t=0;
        while(T-->0){
            long x = sc.nextLong();
        while(x%2==0){
            t+=2;
            x/=2;
        }
        for(long i=3;i*i <= x;i+=2){
            while(x%i==0){
                t+=i;
                x/=i;
            }
            
        }
        if(x>1) t+=x;
        }
        System.out.print(t);
    }
}