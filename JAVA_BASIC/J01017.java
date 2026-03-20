import java.util.*;
import java.io.*;

public class J01017{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        while(n-->0){
            String s =sc.next();
            int check =0;
            for(int i=1;i<s.length();i++){
                if(Math.abs((s.charAt(i)-'0')-(s.charAt(i-1)-'0'))!=1){
                    System.out.println("NO");
                    check =1;
                    break;
                }
            }
            if(check==0) System.out.println("YES");
        }
    }
}