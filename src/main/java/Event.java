public class Event {
    private String name;
    private String parameter;

    public Event(String name, String parameter) {
        this.name = name;
        this.parameter = parameter;
    }

    public String getName() {
        return name;
    }

    public String getParameter() {
        return parameter;
    }

    @Override
    public String toString() {
        return "Event{name='" + name + "', parameter='" + parameter + "'}";
    }
}