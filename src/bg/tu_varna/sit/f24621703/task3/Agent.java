package bg.tu_varna.sit.f24621703.task1;

public class Agent {

    private String firstName;
    private String lastName;

    public Agent(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void addProperty(Property property) {
        Agency.getInstance().addProperty(property);
    }

    public void sellProperty(Property property) {
        Agency.getInstance().removeProperty(property);
    }

    public void showProperties() {
        for (Property property : Agency.getInstance().getProperties()) {
            System.out.println(property);
        }
    }
}