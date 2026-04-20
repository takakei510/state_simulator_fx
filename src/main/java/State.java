public class State {
    private String name;
    private boolean isInitial;
    private String action;
    private String actName;
    private String actPrm1;
    private String actPrm2;

    public State(String name, boolean isInitial, String action, String actName, String actPrm1, String actPrm2) {
        this.name = name;
        this.isInitial = isInitial;
        this.action = action;
        this.actName = actName;
        this.actPrm1 = actPrm1;
        this.actPrm2 = actPrm2;
    }

    public String getName() {
        return name;
    }

    public boolean isInitial() {
        return isInitial;
    }

    public String getAction() {
        return action;
    }

    public String getActName() {
        return actName;
    }

    public String getActPrm1() {
        return actPrm1;
    }

    public String getActPrm2() {
        return actPrm2;
    }

    @Override
    public String toString() {
        return "State{name='" + name + "', isInitial=" + isInitial
                + ", action='" + action + "', actName='" + actName
                + "', actPrm1='" + actPrm1 + "', actPrm2='" + actPrm2 + "'}";
    }
}