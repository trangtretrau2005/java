import java.util.Scanner;

public class J01012{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T= sc.nextInt();
        while(T-->0){
            int cnt=0;

            int x =sc.nextInt();

            for(int i=1; i<Math.sqrt(x); i++){
                if(x%i==0){
                    if(i%2==0) cnt++;
                    if((x/i)%2==0) cnt++;
                }

            }
            if((int)Math.sqrt(x)*(int)Math.sqrt(x)==x && (int)Math.sqrt(x)%2==0) cnt++;
            System.out.println(cnt);
        }
    }
}