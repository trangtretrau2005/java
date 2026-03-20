import java.util.*;

public class J02034{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] t = new int[n];
        int [] a = new int[201];
        int m = 0;
        for(int i=0;i<n;i++){
            t[i]=sc.nextInt();
            a[t[i]]=1;
            m = Math.max(m,t[i]);
        }
        boolean check=false;
        for(int i=1;i<=m;i++){
            if(a[i]==0) {
                System.out.println(i);
                check=true;
        }}
        if(check==false) System.out.println("Excellent!");
    
}}