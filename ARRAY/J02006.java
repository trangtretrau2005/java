import java.util.*;

public class J02006{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int []a = new int[x];
        int y = sc.nextInt();
        int []b = new int[y];
        TreeSet<Integer> set = new TreeSet<>();
        for(int i=0;i<x;i++){
            a[i]=sc.nextInt();
            set.add(a[i]);
        }
        for(int i=0;i<y;i++){
            b[i]=sc.nextInt();
            set.add(b[i]);
        }
        for(Integer i :set){
            System.out.print(i+" ");
        }
    }
}