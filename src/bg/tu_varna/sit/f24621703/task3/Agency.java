package bg.tu_varna.sit.f24621703.task1;

import java.util.ArrayList;
import java.util.List;

public class Agency {

    private static Agency instance;
    private List<Property> properties;

    private Agency() {
        properties = new ArrayList<>();
    }

    public static Agency getInstance() {
        if (instance == null) {
            instance = new Agency();
        }
        return instance;
    }

    public void addProperty(Property property) {
        properties.add(property);
    }

    public void removeProperty(Property property) {
        properties.remove(property);
    }

    public List<Property> getProperties() {
        return properties;
    }
}