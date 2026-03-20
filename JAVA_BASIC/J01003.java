import java.util.*;
import java.io.*;

public class J01003{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        if(a==0&&b!=0)
            System.out.println("VN");
        else if(a==0&&b==0)
            System.out.println("VSN");
        else 
            System.out.printf("%.2f\n", (double)-b/a);
    }
}