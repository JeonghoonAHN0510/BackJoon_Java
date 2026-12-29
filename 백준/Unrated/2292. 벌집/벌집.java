import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int N = Integer.parseInt(br.readLine());

        int T = 1;
        int count = 1;

        while (T < N) {
            T += 6 * count;

            count++;
        }

        bw.write(String.valueOf(count));
        bw.flush();
        bw.close();
    }
}