import java.util.*;

public class J02014{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T= sc.nextInt();
        while(T-->0){
            int n = sc.nextInt();
            int [] a = new int[n];
            long sumt = 0;
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
                sumt+=a[i];
            }
            long sump=sumt;
            long [] sum_l = new long[n];
            long [] sum_r = new long[n];
                for(int i=0;i<n;i++){
                    sumt -= a[i];
                    sum_l[i] = sumt;
                    sump-=a[n-1-i];
                    sum_r[n-1-i] = sump;
                
            }
            boolean check = false;
            for(int i=0;i<n;i++){
                if(sum_l[i] == sum_r[i]){
                    System.out.println(i+1);
                    check = true;
                    break;
                }
            }
            if(!check) System.out.println(-1);
        }
    }
}