import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class XmlLoader {

    public static StateMachine loadFromResource(String resourceName) {
        List<State> states = new ArrayList<>();
        List<Transition> transitions = new ArrayList<>();

        try (InputStream input = XmlLoader.class.getClassLoader().getResourceAsStream(resourceName)) {
            if (input == null) {
                throw new IllegalArgumentException("リソースが見つかりません: " + resourceName);
            }

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(input);
            document.getDocumentElement().normalize();

            NodeList stateNodes = document.getElementsByTagName("state");

            for (int i = 0; i < stateNodes.getLength(); i++) {
                Element stateElement = (Element) stateNodes.item(i);

                String stateName = stateElement.getAttribute("name");
                String action = stateElement.getAttribute("action");
                String actName = stateElement.getAttribute("act_name");
                String actPrm1 = stateElement.getAttribute("act_prm1");
                String actPrm2 = stateElement.getAttribute("act_prm2");

                boolean isInitial = (i == 0);

                State state = new State(stateName, isInitial, action, actName, actPrm1, actPrm2);
                states.add(state);

                NodeList transitionNodes = stateElement.getElementsByTagName("transition");
                for (int j = 0; j < transitionNodes.getLength(); j++) {
                    Element transitionElement = (Element) transitionNodes.item(j);

                    String transitionName = transitionElement.getAttribute("name");
                    String to = transitionElement.getAttribute("to");
                    String event = transitionElement.getAttribute("event");
                    String eventPrm = transitionElement.getAttribute("event_prm");

                    Transition transition = new Transition(
                            transitionName,
                            stateName,
                            to,
                            event,
                            eventPrm
                    );

                    transitions.add(transition);
                }
            }

            return new StateMachine(states, transitions);

        } catch (Exception e) {
            throw new RuntimeException("XMLの読み込みに失敗しました: " + e.getMessage(), e);
        }
    }
}