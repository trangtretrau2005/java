import java.util.*;

public class J02007{
    static int []b = new int[100001];
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T= sc.nextInt();
        int cnt=0;
        while(T-->0){
        int x = sc.nextInt();
        int [] a = new int[x];
        for(int i=0;i<x;i++){
            a[i]=sc.nextInt();
            b[a[i]]++;
        }
        cnt++;
        System.out.println("Test "+cnt+": ");
        for(int i=0;i<x;i++){
            if(b[a[i]]!=0){{
            System.out.println(a[i]+" xuat hien "+b[a[i]]+" lan");
                b[a[i]]=0;
            }
        }
        }

    }
}
}