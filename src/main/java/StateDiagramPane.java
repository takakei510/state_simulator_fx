import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;

public class StateDiagramPane extends Pane {
    private final StateMachine machine;
    private final Map<String, Double> xMap = new HashMap<>();
    private final Map<String, Double> yMap = new HashMap<>();

    public StateDiagramPane(StateMachine machine) {
        this.machine = machine;
        setPrefSize(700, 500);
        redraw();
    }

    public void redraw() {
        getChildren().clear();
        layoutStates();
        drawTransitions();
        drawStates();
    }

    private void layoutStates() {
        xMap.clear();
        yMap.clear();

        List<State> states = machine.getStates();
        int n = states.size();

        double centerX = 320;
        double centerY = 220;
        double radius = 150;

        for (int i = 0; i < n; i++) {
            double angle = 2 * Math.PI * i / n;
            double x = centerX + radius * Math.cos(angle);
            double y = centerY + radius * Math.sin(angle);

            xMap.put(states.get(i).getName(), x);
            yMap.put(states.get(i).getName(), y);
        }
    }

    private void drawTransitions() {
        for (Transition t : machine.getTransitions()) {
            double x1 = xMap.get(t.getFrom());
            double y1 = yMap.get(t.getFrom());
            double x2 = xMap.get(t.getTo());
            double y2 = yMap.get(t.getTo());

            if (t.getFrom().equals(t.getTo())) {
                Circle loop = new Circle(x1, y1 - 40, 20);
                loop.setFill(Color.TRANSPARENT);
                loop.setStroke(Color.GRAY);
                getChildren().add(loop);

                Text label = new Text(x1 + 20, y1 - 55, t.getEvent() + "(" + t.getEventPrm() + ")");
                getChildren().add(label);
                continue;
            }

            Line line = new Line(x1, y1, x2, y2);
            line.setStroke(Color.GRAY);

            double midX = (x1 + x2) / 2;
            double midY = (y1 + y2) / 2;
            Text label = new Text(midX, midY, t.getEvent() + "(" + t.getEventPrm() + ")");

            getChildren().addAll(line, label);
        }
    }

    private void drawStates() {
        for (State s : machine.getStates()) {
            double x = xMap.get(s.getName());
            double y = yMap.get(s.getName());

            Circle circle = new Circle(x, y, 30);
            circle.setStroke(Color.BLACK);

            if (s.getName().equals(machine.getCurrentState().getName())) {
                circle.setFill(Color.LIGHTGREEN);
            } else {
                circle.setFill(Color.WHITE);
            }

            getChildren().add(circle);

            if (s.isInitial()) {
                Circle inner = new Circle(x, y, 25);
                inner.setFill(Color.TRANSPARENT);
                inner.setStroke(Color.BLACK);
                getChildren().add(inner);
            }

            Text stateName = new Text(x - 10, y + 5, s.getName());
            getChildren().add(stateName);
        }
    }
}