import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder result = new StringBuilder();

        int max = 0;
        int maxOrder = 0;

        for (int i = 1; i < 10; i++) {
            int x = Integer.parseInt(br.readLine());

            if (x > max) {
                max = x;
                maxOrder = i;
            }
        }

        result.append(max).append("\n").append(maxOrder);

        bw.write(String.valueOf(result));
        bw.flush();
        bw.close();
    }
}