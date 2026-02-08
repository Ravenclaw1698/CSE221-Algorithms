import java.io.*;
import java.util.StringTokenizer;

public class A {
    
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;


    static String next(){
        try {
            while (st == null || !st.hasMoreTokens()){
                String line = br.readLine();
                if (line == null) return null;
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        } catch (IOException e) {
            return null;
        }
    }
    static int nextInt(){
        return Integer.parseInt(next());
    }

    public static void main(String[] args) {
        int T = nextInt();

        for (int i = 0; i < T; i++){
            int N = nextInt();

            if(N % 2 == 0){
                System.out.println(N + " is an Even number.");
            }
            else {
                System.out.println(N + " is an Odd number.");
            }
        }
    }
}
