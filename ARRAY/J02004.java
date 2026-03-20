import java.util.Scanner;

public class J02004{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            int n = sc.nextInt();
            int []a = new int[n];
            for(int i=0;i<n;i++){
                a[i]= sc.nextInt();
            }
            int l =0;
            int r=n-1;
            boolean check = true;
            while(l<=r){
                if(a[l]!=a[r]){
                    System.out.println("NO");
                    check = false;
                    break;
                }
                else{
                    l++;
                    r--;
                }
            }
            if(check) System.out.println("YES");
        }
    }
}