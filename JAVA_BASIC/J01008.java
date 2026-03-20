import java.util.Scanner;

public class J01008{
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        int cnt=0;
        while(T-->0){
            cnt++;
            int n=sc.nextInt();
            System.out.print("Test "+cnt+": ");
            int tmp=0;
            while(n%2==0){
                tmp++;
                n/=2;
            }
            if(tmp>0) System.out.print("2("+tmp+") ");
            for(int i=3;i*i<=n;i+=2){
                if(n%i==0){
                    int t=0;
                    while(n%i==0){
                        t++;
                        n/=i;
                    }
                    System.out.print(i+"("+t+") ");
                }
            }
            if(n>1) System.out.print(n+"(1) ");
            System.out.println();
        }
    }
}