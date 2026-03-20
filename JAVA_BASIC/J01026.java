import java.io.*;
import java.util.*;

public class J01026{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int test;
        test = sc.nextInt();
        while(test-->0){
            int x = sc.nextInt();
            if(check(x)==1)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
    public static int check(int x){
        if(Math.pow((float)Math.sqrt(x), 2)==x)
            return 1;
        else
            return 0;
    }
}