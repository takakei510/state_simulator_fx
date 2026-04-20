import java.util.ArrayList;
import java.util.List;

public class StateMachine {
    private List<State> states;
    private List<Transition> transitions;
    private State currentState;
    private List<String> history;

    public StateMachine(List<State> states, List<Transition> transitions) {
        this.states = states;
        this.transitions = transitions;
        this.history = new ArrayList<>();
        this.currentState = findInitialState();

        if (this.currentState == null) {
            throw new IllegalArgumentException("初期状態が見つかりません。");
        }

        history.add("Start: " + currentState.getName());
    }

    private State findInitialState() {
        for (State state : states) {
            if (state.isInitial()) {
                return state;
            }
        }
        return null;
    }

    private State findStateByName(String name) {
        for (State state : states) {
            if (state.getName().equals(name)) {
                return state;
            }
        }
        return null;
    }

    public State getCurrentState() {
        return currentState;
    }

    public List<State> getStates() {
        return states;
    }

    public List<Transition> getTransitions() {
        return transitions;
    }

    public List<String> getHistory() {
        return history;
    }

    public boolean trigger(Event inputEvent) {
        for (Transition transition : transitions) {
            boolean sameFrom = transition.getFrom().equals(currentState.getName());
            boolean sameEvent = transition.getEvent().equals(inputEvent.getName());
            boolean sameEventPrm = transition.getEventPrm().equals(inputEvent.getParameter());

            if (sameFrom && sameEvent && sameEventPrm) {
                State nextState = findStateByName(transition.getTo());

                if (nextState == null) {
                    throw new IllegalStateException("遷移先の状態が見つかりません: " + transition.getTo());
                }

                history.add(currentState.getName() + " -> " + nextState.getName()
                        + " [event=" + inputEvent.getName()
                        + ", eventPrm=" + inputEvent.getParameter() + "]");

                currentState = nextState;
                return true;
            }
        }
        return false;
    }
}