import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringBuilder result = new StringBuilder();

        int X = Integer.parseInt(br.readLine());

        int T = 0;
        int numerator = 0;
        int denominator = 0;

        for (int i = 1; ; i++) {
            int fraction = i + 1;
            if (T < X && T + i >= X) {
                if (i % 2 == 0) {
                    numerator = X - T;
                    denominator = fraction - numerator;
                } else {
                    denominator = X - T;
                    numerator = fraction - denominator;
                }
                break;
            }
            T += i;
        }

        result.append(numerator).append("/").append(denominator);

        bw.write(String.valueOf(result));
        bw.flush();
        bw.close();
    }
}