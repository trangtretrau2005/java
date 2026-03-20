import java.util.*;
import java.io.*;

public class J01024 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int test = sc.nextInt();
        while(test-->0){
            String s = sc.next();
            for(int i =0;i<s.length();i++){
                if(s.charAt(i)!='0'&&s.charAt(i)!='1'&&s.charAt(i)!='2'){
                    System.out.println("NO");
                        break;
                }
                else{
                    if(i==s.length()-1)
                        System.out.println("YES");
                }
            }
        }
        
}
}