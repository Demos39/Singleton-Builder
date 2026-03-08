package bg.tu_varna.sit.f24621703.task1;

public class Property {

    private String type;
    private String city;
    private String district;
    private String street;
    private double area;
    private double price;
    private int rooms;
    private int bathrooms;

    private Property(Builder builder) {
        this.type = builder.type;
        this.city = builder.city;
        this.district = builder.district;
        this.street = builder.street;
        this.area = builder.area;
        this.price = builder.price;
        this.rooms = builder.rooms;
        this.bathrooms = builder.bathrooms;
    }

    public static class Builder {

        private String type;
        private String city;
        private String district;
        private String street;
        private double area;
        private double price;
        private int rooms;
        private int bathrooms;

        public Builder(String type, double price) {
            this.type = type;
            this.price = price;
        }

        public Builder city(String city) {
            this.city = city;
            return this;
        }

        public Builder district(String district) {
            this.district = district;
            return this;
        }

        public Builder street(String street) {
            this.street = street;
            return this;
        }

        public Builder area(double area) {
            this.area = area;
            return this;
        }

        public Builder rooms(int rooms) {
            this.rooms = rooms;
            return this;
        }

        public Builder bathrooms(int bathrooms) {
            this.bathrooms = bathrooms;
            return this;
        }

        public Property build() {
            return new Property(this);
        }
    }

    @Override
    public String toString() {
        return "Property{" +
                "type='" + type + '\'' +
                ", city='" + city + '\'' +
                ", district='" + district + '\'' +
                ", street='" + street + '\'' +
                ", area=" + area +
                ", price=" + price +
                ", rooms=" + rooms +
                ", bathrooms=" + bathrooms +
                '}';
    }
}