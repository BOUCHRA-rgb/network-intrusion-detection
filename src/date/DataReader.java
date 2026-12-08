package date;

import model.Connection;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DataReader {

    public static List<Connection> read(Path file) throws IOException {
        // read the whole file: one String per line
        List<String> lines = Files.readAllLines(file);

        // the list we will fill and return
        List<Connection> connections = new ArrayList<>();

        for (String line : lines) {
            if (line.isBlank()) {
                continue; // skip empty lines
            }

            // cut the line into fields (separated by spaces or tabs)
            String[] fields = line.trim().split("\\s+");

            String state = fields[3];
            int count = Integer.parseInt(fields[22]);
            String label = fields[41];

            // the 7 numbers used later by the AI
            double[] values = {
                    Double.parseDouble(fields[0]),   // duration
                    Double.parseDouble(fields[4]),   // bytes sent
                    Double.parseDouble(fields[5]),   // bytes received
                    Double.parseDouble(fields[22]),  // count
                    Double.parseDouble(fields[23]),  // srv_count
                    Double.parseDouble(fields[24]),  // serror_rate
                    Double.parseDouble(fields[28])   // same_srv_rate
            };

            // anything that is not "normal" is an attack
            boolean attack = !label.equalsIgnoreCase("normal");

            connections.add(new Connection(state, count, values, attack));
        }

        return connections;
    }
}