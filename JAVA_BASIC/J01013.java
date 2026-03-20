import java.util.Scanner;

public class J01013{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            long n=sc.nextLong();
            long t=0;
            while(n%2==0){
                t++;
                n/=2;

                }
                System.out.println(t);
            }
        }
    }