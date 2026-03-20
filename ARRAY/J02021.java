import java.util.*;

public class J02021{
    static int [] a = new int[11];
    static int cnt=0;
    public static void Try(int i, int n, int k){
        for(int j = a[i-1]+1;j<=n-k+i;j++){
            a[i]=j;
            if(i==k){
                    cnt++;
                for(int x=1;x<=k;x++){
                    System.out.print(a[x]);
                }
                System.out.print(" ");
            }
            else Try(i+1,n,k);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k =sc.nextInt();
        Try(1,n,k);
        System.out.println();
        System.out.println("Tong cong co "+cnt+" to hop");
    }
}