import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder result = new StringBuilder();
        
        int A = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());
        
        result.append((A + B) % C).append("\n");
        result.append(((A % C) + (B % C)) % C).append("\n");
        result.append((A * B) % C).append("\n");
        result.append(((A % C) * (B % C)) % C);

        bw.write(String.valueOf(result));

        bw.flush();
        bw.close();
    }
}