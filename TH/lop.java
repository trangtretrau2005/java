import java.util.*;

public class lop{
    public static int binary(int[]a,int key){
        int l=0;
        int r=a.length-1;
        while(l<=r){
            int mid=(l+r)/2;
            if(a[mid]==key) return mid;
            else if(a[mid]<key) l=mid+1;
            else r=mid-1;
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int [] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int key=sc.nextInt();
        System.out.println(binary(a,key));

    }
}