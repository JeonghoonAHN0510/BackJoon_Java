import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder result = new StringBuilder();

        int input = Integer.parseInt(br.readLine());

        if (input % 4 == 0 && input % 100 != 0 || input % 400 == 0) {
            result.append("1");
        } else {
            result.append("0");
        }

        bw.write(String.valueOf(result));
        bw.flush();
        bw.close();
    }
}