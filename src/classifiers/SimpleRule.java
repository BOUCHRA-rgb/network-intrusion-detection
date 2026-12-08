package classifiers;

import model.Classifier;
import model.Connection;

public class SimpleRule implements Classifier {

    private final int threshold;

    public SimpleRule(int threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean isAttack(Connection c) {
        // suspicious if the connection did not end normally
        // or if there were too many connections to the same host
        return !c.state().equals("SF") || c.count() > threshold;
    }
}
