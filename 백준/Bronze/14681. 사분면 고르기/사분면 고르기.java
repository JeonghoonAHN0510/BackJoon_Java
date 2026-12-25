import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder result = new StringBuilder();

        int x = Integer.parseInt(br.readLine());
        int y = Integer.parseInt(br.readLine());

        if (x > 0 && y > 0) {
            result.append("1");
        } else if (x > 0 && y < 0) {
            result.append("4");
        } else if (x < 0 && y < 0) {
            result.append("3");
        } else {
            result.append("2");
        }

        bw.write(String.valueOf(result));
        bw.flush();
        bw.close();
    }
}