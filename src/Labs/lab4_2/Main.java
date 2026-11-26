package Labs.lab4_2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        PriorityQueueImpl queue = new PriorityQueueImpl();
        StringBuilder output = new StringBuilder();
        String line;

        while ((line = input.readLine()) != null) {
            StringTokenizer tokens = new StringTokenizer(line);

            if (!tokens.hasMoreTokens()) {
                continue;
            }

            switch (tokens.nextToken()) {
                case "enqueue":
                    queue.enqueue(Integer.parseInt(tokens.nextToken()));
                    break;

                case "inc":
                    long id = Long.parseLong(tokens.nextToken());
                    int addition = Integer.parseInt(tokens.nextToken());
                    queue.increment(id, addition);
                    break;

                case "dequeue-max":
                    long number = queue.maxInsertionNumber();
                    Integer value = queue.dequeueMax();

                    if (value == null) {
                        output.append('*');
                    } else {
                        output.append(number).append(' ').append(value);
                    }

                    output.append('\n');
                    break;
            }
        }

        System.out.print(output);
    }
}
