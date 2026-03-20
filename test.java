import java.util.*;
import java.io.*;

public class test{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("My name is: "+a);
    }
    public static int gcd(int a, int b){
        if (b == 0) return a;
        return gcd(b, a % b);
    }
    public static void thutuc(String s){
        if(s.equals("Hello")){
            System.out.println("Hi");
        } else if (s.equals("Bye")){
            System.out.println("Goodbye");
        } else {
            System.out.println("Unknown");
        }
    }
}