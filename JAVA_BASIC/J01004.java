import java.util.*;
import java.io.*;

public class J01004{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        while(x-->0){
            long a = sc.nextLong();
            if(check(a)==1)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
    public static int check(long a){
        for(int i =2;i<=Math.sqrt(a);i++){
            if(a%i==0)
                return 0;
        }
        return 1;
    }
}