import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int N = Integer.parseInt(br.readLine());
        String input = br.readLine();

        int result = 0;
        for (int i = 0; i < N; i++) {
            char c = input.charAt(i);
            result += Integer.parseInt(c + "");
        }

        bw.write(String.valueOf(result));
        bw.flush();
        bw.close();
    }
}