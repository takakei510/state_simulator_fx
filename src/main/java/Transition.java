public class Transition {
    private String name;
    private String from;
    private String to;
    private String event;
    private String eventPrm;

    public Transition(String name, String from, String to, String event, String eventPrm) {
        this.name = name;
        this.from = from;
        this.to = to;
        this.event = event;
        this.eventPrm = eventPrm;
    }

    public String getName() {
        return name;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public String getEvent() {
        return event;
    }

    public String getEventPrm() {
        return eventPrm;
    }

    @Override
    public String toString() {
        return "Transition{name='" + name + "', from='" + from + "', to='" + to
                + "', event='" + event + "', eventPrm='" + eventPrm + "'}";
    }
}