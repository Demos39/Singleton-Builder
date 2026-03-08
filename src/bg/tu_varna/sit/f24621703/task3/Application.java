package bg.tu_varna.sit.f24621703.task1;

public class Application {

    public static void main(String[] args) {

        Agent agent = new Agent("Dimitur", "Romanov");

        Property property1 = new Property.Builder("Apartment", 120000)
                .city("Varna")
                .district("Center")
                .street("Shipka")
                .area(85)
                .rooms(3)
                .bathrooms(1)
                .build();

        Property property2 = new Property.Builder("House", 250000)
                .city("Varna")
                .district("Trakata")
                .street("Panorama")
                .area(150)
                .rooms(5)
                .bathrooms(2)
                .build();

        agent.addProperty(property1);
        agent.addProperty(property2);

        System.out.println("Available properties:");
        agent.showProperties();

        System.out.println("\nSelling one property...\n");

        agent.sellProperty(property1);

        System.out.println("Available properties after sale:");
        agent.showProperties();
    }
}