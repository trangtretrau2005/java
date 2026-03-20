import java.util.*;

public class J02022{
    static int [] visited =new int[11];
    static boolean check=false;
    public static void Try(int[]a, int i, int n){
        for(int j =1;j<=n;j++){
            if(visited[j]==0){
                if(i > 1 && Math.abs(j - a[i-1]) == 1) continue;
                else{
                    a[i]=j;
                visited[j]=1;
                 if(i==n){
                    System.out.println();
                for(int x =1;x<=n;x++){
                    check=true;
                    System.out.print(a[x]);
                }
                System.out.println();
            }
                else Try(a,i+1,n);
                visited[j]=0;
            }
                }
            }

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T= sc.nextInt();
        while(T-->0){
            check = false;
            int n = sc.nextInt();
            int []a = new int[n+1];
            Try(a,1,n);
            if(check==false) System.out.println();
        }
    }
}