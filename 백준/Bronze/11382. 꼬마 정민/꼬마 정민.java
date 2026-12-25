import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        String[] inputs = br.readLine().split(" ");

        long result = 0;

        for (String input : inputs) {
            result += Long.parseLong(input);
        }

        bw.write(String.valueOf(result));
        bw.flush();
        bw.close();
    }
}