import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int result = 0;

        int N = Integer.parseInt(br.readLine());
        String[] inputs = br.readLine().split(" ");
        int v = Integer.parseInt(br.readLine());

        for (String input : inputs) {
            int i = Integer.parseInt(input);
            if (i == v) { result++; }
        }

        bw.write(String.valueOf(result));
        bw.flush();
        bw.close();
    }
}