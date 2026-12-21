import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());

        StringBuilder result = new StringBuilder();

        result.append(a + b).append("\n");
        result.append(a - b).append("\n");
        result.append(a * b).append("\n");
        result.append(a / b).append("\n");
        result.append(a % b).append("\n");

        bw.write(String.valueOf(result));

        bw.flush();
        bw.close();
    }
}