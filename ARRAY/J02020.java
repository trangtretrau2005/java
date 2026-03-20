import java.util.*;

public class J02020{
    static int  cnt=0;
    static int [] c = new int[11];
    public static void Try( int i, int n, int k){
        for(int j=c[i-1]+1;j<=n-k+i;j++){
            c[i]=j;
            if(i==k){
                 cnt++;
                for(int x = 1;x<k+1;x++){
                    System.out.print(c[x]+" ");
                   
                }
                System.out.println();
            }
            else Try(i+1,n,k);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        Try(1,a,b);
        System.out.println("Tong cong co "+cnt+" to hop");
    }
}