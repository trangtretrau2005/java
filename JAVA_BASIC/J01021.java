import java.util.*;
import java.io.*;

public class J01021{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int test = sc.nextInt();
        while(test-->0){
           String s = sc.next();
           int cnt=s.charAt(0)-'0';
           for(int i =1;i<s.length();i++){
                if(Math.abs(s.charAt(i)-'0'-s.charAt(i-1)+ '0')!=2){
                    System.out.println("NO");
                    break;
                }
                else{
                    cnt+=s.charAt(i)-'0';
                    if(i==s.length()-1)
                        System.out.println(cnt%10==0?"YES":"NO");
                }
           }

        }
    }
}