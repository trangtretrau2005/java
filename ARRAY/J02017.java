import java.util.*;

public class J02017{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        ArrayList<Integer> a = new ArrayList<>();
        for(int i=0;i<n;i++){
            a.add(sc.nextInt());
        }
        int cnt = 0;
        while(cnt<a.size()-1){
            if((a.get(cnt)+a.get(cnt+1))%2==0){
                a.remove(cnt);
                a.remove(cnt);
                if(cnt > 0) cnt--; 
            }
            else{
                cnt++;
            }
        }
        System.out.println(a.size());
    }
}