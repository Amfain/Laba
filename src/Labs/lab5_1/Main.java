package Labs.lab5_1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader =
                new BufferedReader(new InputStreamReader(System.in));

        HashMap<String, String> map = new HashMapImpl<>();
        String line;

        while ((line = reader.readLine()) != null) {
            StringTokenizer tokens = new StringTokenizer(line);
            String command = tokens.nextToken();
            String key = tokens.nextToken();

            switch (command) {
                case "put":
                    String value = tokens.nextToken();
                    map.put(key, value);
                    break;

                case "get":
                    System.out.println(map.getValue(key));
                    break;

                case "delete":
                    map.delete(key);
                    break;
            }
        }
    }
}
