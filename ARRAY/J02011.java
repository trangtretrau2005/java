import java.util.*;

public class J02011{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] a = new int[n];
        for(int i=0;i<n;i++){   
            a[i]=sc.nextInt();
        }
        int [] b = a.clone();
        Arrays.sort(b);
        int cnt=1;
        while(cnt<=n-1){
            System.out.print("Buoc "+cnt+": ");
            int tmp=cnt-1;
        for(int i=cnt;i<n;i++){
            
            if(a[i]<a[tmp]){
                tmp=i;
            }
        }
        int temp=a[tmp];
        a[tmp]=a[cnt-1];
        a[cnt-1]=temp;
        cnt++;
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }
}}