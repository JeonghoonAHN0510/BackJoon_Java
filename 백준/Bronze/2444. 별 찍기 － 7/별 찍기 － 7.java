import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder result = new StringBuilder();

        int N = Integer.parseInt(br.readLine());

        for (int i = 1; i <= N; i++) {
            result.append(" ".repeat(N - i)).append("*".repeat(2 * i - 1)).append('\n');
        }
        for (int i = N - 1; i >= 1; i--) {
            result.append(" ".repeat(N - i)).append("*".repeat(2 * i - 1)).append('\n');
        }

        bw.write(String.valueOf(result));
        bw.flush();
        bw.close();
    }
}