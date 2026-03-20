import java.util.*;

public class J02012{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int [] a = new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int [] b = new int[n];
        int cnt=0;
        while(cnt<n){
            System.out.print("Buoc "+cnt+": ");
            Arrays.sort(a,0,cnt+1);
            for(int i=0;i<cnt+1;i++){
                System.out.print(a[i]+" ");
            }
            System.out.println();
            cnt++;
        }

    }
}