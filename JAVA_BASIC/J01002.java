import java.util.*;
import java.io.*;

public class J01002{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        while(x-->0){
            long a = sc.nextLong();
            System.out.println((a+1)*a/2);
        }
    }
}