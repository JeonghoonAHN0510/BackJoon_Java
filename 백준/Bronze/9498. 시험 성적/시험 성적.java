import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder result = new StringBuilder();

        int input = Integer.parseInt(br.readLine());

        if (input >= 90) {
            result.append("A");
        } else if (input >= 80) {
            result.append("B");
        } else if (input >= 70) {
            result.append("C");
        } else if (input >= 60) {
            result.append("D");
        } else {
            result.append("F");
        }

        bw.write(String.valueOf(result));
        bw.flush();
        bw.close();
    }
}