import java.util.Scanner;

public class J01010{
    public static int check(char x){
        if(x=='0'||x=='8'||x=='9') return 0;
        if(x=='1') return 1;
        else return -1;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T= sc.nextInt();
        while(T-->0){
            String n = sc.next();
            String res="";
            boolean flag=false;
            for(int i=0;i<n.length();i++){
                if(check(n.charAt(i))==-1){
                    System.out.println("INVALID");
                    flag=true;
                    break;
                }
                else res+=check(n.charAt(i));
            }
            if(flag==false){
                long num=Long.parseLong(res);
                if(num==0) System.out.println("INVALID");
                else
                    System.out.println(num);
            }
        }
        }
    }
