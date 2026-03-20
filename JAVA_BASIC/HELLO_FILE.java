import java.util.*;
import java.io.*;

public class HELLO_FILE{
    public static void main(String[] args){
        try{
        BufferedReader br = new BufferedReader(new FileReader("Hello.txt"));
        String line = br.readLine();
        while(line != null){
            System.out.println(line);
            line = br.readLine();
        }
        br.close();
        }
        catch(IOException e){
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}