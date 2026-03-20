import java.util.*;
import java.io.*;

public class J01006 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        while(n -->0){
                    long f1= 1;
        long f2 = 1;
            int a = sc.nextInt();
            if(a==1 || a==2){
                System.out.println(1);
            }else{
                for(int i=3; i<=a; i++){
                    long f3 = f1+f2;
                    f1 = f2;
                    f2 = f3;
                }
                System.out.println(f2);
            }
        }
    }
}