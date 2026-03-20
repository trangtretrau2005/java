import java.util.*;

public class J02013{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int [] a = new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int []b = a.clone();
        Arrays.sort(b);
        int cnt=1;
        while(!Arrays.equals(a, b)){
            System.out.print("Buoc "+cnt+": ");
            cnt++;
            for(int i=0;i<n-1;i++){
                if(a[i]>a[i+1]){
                    int temp=a[i];
                    a[i]=a[i+1];
                    a[i+1]=temp;
                }   
            }
            for(int i=0;i<n;i++){
                System.out.print(a[i]+" ");
            }
            System.out.println();
        }
    }
}