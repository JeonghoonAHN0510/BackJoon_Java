import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder result = new StringBuilder();

        int[] arr = new int[26];
        for (int i = 0; i < 26; i++) arr[i] = -1;

        String S = br.readLine();
        for (int i = 0; i < S.length(); i++) {
            if (arr[S.charAt(i) - 'a'] == -1) {
                arr[S.charAt(i) - 'a'] = i;
            }
        }

        for (int i = 0; i < 26; i++) result.append(arr[i]).append(" ");

        bw.write(String.valueOf(result));
        bw.flush();
        bw.close();
    }
}