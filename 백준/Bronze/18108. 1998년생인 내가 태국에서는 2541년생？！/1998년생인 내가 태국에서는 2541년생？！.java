import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder result = new StringBuilder();

        String input = st.nextToken();
        int y = Integer.parseInt(input);

        result.append(y - 543);

        bw.write(String.valueOf(result));

        bw.flush();
        bw.close();
    }
}