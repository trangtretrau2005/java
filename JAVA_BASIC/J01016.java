import java.util.*;
import java.io.*;

public class J01016{
    public static void main(String[]ảgs){
        Scanner sc=new Scanner(System.in);
        String s = sc.next();
        int sum =0;
        for(int i=0;i<s.length();i++){
           if(s.charAt(i)=='4'||s.charAt(i)=='7')    {
               sum++;
           }
        }
        if(sum==4||sum==7){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}