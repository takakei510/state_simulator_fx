import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        StateMachine machine = XmlLoader.loadFromResource("sample_xml.xml");
        StateDiagramPane diagramPane = new StateDiagramPane(machine);

        Label currentStateLabel = new Label();
        Label actionLabel = new Label();
        Label actNameLabel = new Label();
        Label actPrm1Label = new Label();
        Label actPrm2Label = new Label();

        updateStateInfo(machine, currentStateLabel, actionLabel, actNameLabel, actPrm1Label, actPrm2Label);

        TextField eventField = new TextField();
        eventField.setPromptText("event");

        TextField eventPrmField = new TextField();
        eventPrmField.setPromptText("event_prm");

        Button triggerButton = new Button("遷移");
        Button resetButton = new Button("再描画");

        TextArea logArea = new TextArea();
        logArea.setEditable(false);
        logArea.setPrefRowCount(12);

        VBox rightPanel = new VBox(
                10,
                currentStateLabel,
                new Label("action情報"),
                actionLabel,
                actNameLabel,
                actPrm1Label,
                actPrm2Label,
                new Separator(),
                new Label("event"),
                eventField,
                new Label("event_prm"),
                eventPrmField,
                triggerButton,
                resetButton,
                new Label("ログ"),
                logArea
        );

        rightPanel.setPadding(new Insets(10));
        rightPanel.setPrefWidth(280);

        triggerButton.setOnAction(e -> {
            String eventName = eventField.getText().trim();
            String eventPrm = eventPrmField.getText().trim();

            if (eventName.isEmpty() || eventPrm.isEmpty()) {
                logArea.appendText("event / event_prm を入力してください\n");
                return;
            }

            Event inputEvent = new Event(eventName, eventPrm);
            boolean result = machine.trigger(inputEvent);

            if (result) {
                logArea.appendText("遷移成功: " + inputEvent + "\n");
            } else {
                logArea.appendText("遷移失敗: " + inputEvent + "\n");
            }

            updateStateInfo(machine, currentStateLabel, actionLabel, actNameLabel, actPrm1Label, actPrm2Label);
            diagramPane.redraw();

            eventField.clear();
            eventPrmField.clear();
        });

        resetButton.setOnAction(e -> {
            updateStateInfo(machine, currentStateLabel, actionLabel, actNameLabel, actPrm1Label, actPrm2Label);
            diagramPane.redraw();
        });

        BorderPane root = new BorderPane();
        root.setCenter(diagramPane);
        root.setRight(rightPanel);

        Scene scene = new Scene(root, 1000, 560);
        stage.setTitle("State Simulator FX");
        stage.setScene(scene);
        stage.show();
    }

    private void updateStateInfo(
            StateMachine machine,
            Label currentStateLabel,
            Label actionLabel,
            Label actNameLabel,
            Label actPrm1Label,
            Label actPrm2Label
    ) {
        State current = machine.getCurrentState();

        currentStateLabel.setText("現在状態: " + current.getName());
        actionLabel.setText("action: " + current.getAction());
        actNameLabel.setText("act_name: " + current.getActName());
        actPrm1Label.setText("act_prm1: " + current.getActPrm1());
        actPrm2Label.setText("act_prm2: " + current.getActPrm2());
    }

    public static void main(String[] args) {
        launch();
    }
}