package evaluation;
import model.Classifier;
import model.Connection;

import java.util.List;

public class Evaluation {

    public static void print(String name, Classifier model, List<Connection> data) {
        int detected = 0;      // attacks correctly flagged
        int missed = 0;        // attacks not seen
        int falseAlarms = 0;   // normal traffic flagged by mistake

        for (Connection c : data) {
            boolean alert = model.isAttack(c);

            if (c.attack() && alert) {
                detected++;
            } else if (c.attack()) {
                missed++;
            } else if (alert) {
                falseAlarms++;
            }
        }

        double recall = 100.0 * detected / (detected + missed);
        double precision = 100.0 * detected / (detected + falseAlarms);

        System.out.printf("%s: recall %.1f %%, precision %.1f %%, false alarms %d%n",
                name, recall, precision, falseAlarms);
    }
}

