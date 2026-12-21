import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder result = new StringBuilder();
        
        int A = Integer.parseInt(br.readLine());
        String B = br.readLine();
        for (int i = B.length() - 1; i >= 0 ; i--) {
            int b = Integer.parseInt(String.valueOf(B.charAt(i)));

            result.append(A * b).append("\n");
        }

        result.append(A * Integer.parseInt(B));

        bw.write(String.valueOf(result));

        bw.flush();
        bw.close();
    }
}