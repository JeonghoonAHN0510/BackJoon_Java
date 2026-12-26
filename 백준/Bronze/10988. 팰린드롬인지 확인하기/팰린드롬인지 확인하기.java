import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int result = 1;

        String S = br.readLine();

        int left = 0;
        int right = S.length() - 1;

        while (left < right) {
            if (S.charAt(left) != S.charAt(right)) {
                result = 0;
                break;
            }
            left++;
            right--;
        }


        bw.write(String.valueOf(result));
        bw.flush();
        bw.close();
    }
}