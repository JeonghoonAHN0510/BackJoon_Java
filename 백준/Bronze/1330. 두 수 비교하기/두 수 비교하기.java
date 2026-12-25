import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder result = new StringBuilder();

        String[] inputs = br.readLine().split(" ");

        int A = Integer.parseInt(inputs[0]);
        int B = Integer.parseInt(inputs[1]);

        if (A > B) {
            result.append(">");
        } else if (A < B) {
            result.append("<");
        } else {
            result.append("==");
        }

        bw.write(String.valueOf(result));
        bw.flush();
        bw.close();
    }
}