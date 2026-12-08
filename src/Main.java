import classifiers.SimpleRule;
import date.DataReader;
import evaluation.Evaluation;
import model.Connection;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        List<Connection> train = DataReader.read(Path.of("data", "KDDTrain+.txt"));
        List<Connection> test = DataReader.read(Path.of("data", "KDDTest+.txt"));
        System.out.println("Train: " + train.size() + " | Test: " + test.size());

        for (int threshold : new int[]{20, 50, 100, 200}) {
            Evaluation.print("Threshold " + threshold + " (train)", new SimpleRule(threshold), train);
        }

        Evaluation.print("Threshold 100 (test)", new SimpleRule(100), test);
    }
}
