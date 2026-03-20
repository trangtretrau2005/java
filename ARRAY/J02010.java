import java.util.*;

public class J02020{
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
        while(!Arrays.equals(a,b)){
            System.out.print("Buoc "+cnt+": ");
            for(int i=cnt-1;i<n;i++){
                if(a[i]<a[cnt-1]){
                    int temp=a[i];
                    a[i]=a[cnt-1];
                    a[cnt-1]=temp;
                }
            }
            for(int i=0;i<n;i++){
                System.out.print(a[i]+" ");
            }
            System.out.println();
            cnt++;
        }
    }
}