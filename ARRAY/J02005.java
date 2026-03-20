import java.util.*;

public class J02005{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        int []a = new int[x];
        int []b=new int[y];
        int []c = new int[1000];
        for(int i=0;i<x;i++){
            a[i]= sc.nextInt();
            c[a[i]]=1;
        }
        for(int i=0;i<y;i++){
            b[i]= sc.nextInt();
        }
        Arrays.sort(b);
        for(int i=0;i<y;i++){
            if(c[b[i]]==1){
                System.out.print(b[i]+" ");
                c[b[i]]=0;
            }
        }
    }
}