import java.util.*;

public class J02103{
    public static int tich( int m,int i,int j,int[][]a, int[][]b){
        int res=0;
        for(int x=0;x<m;x++){
            res +=(a[i][x]*b[x][j]);
        }
        return res;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T=sc.nextInt();
        int cnt=1;
        while(T-->0){
            int n = sc.nextInt();
            int m = sc.nextInt();
            System.out.println("Test "+cnt+":");
            int [][] a = new int[n][m];
            int [][] b = new int[m][n];
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    a[i][j]= sc.nextInt();
                    b[j][i]=a[i][j];
                }
                    
            }
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                  int  res= tich(m,i,j,a,b);
                    System.out.print(res+ " ");
                }
                System.out.println();
            }
            
            cnt++;
        }
    }
}