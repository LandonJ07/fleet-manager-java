//Landon Jackson
package lab;


public class Vehicle {
    private String manufacturer;
    private int numberOfCylinders;
    private String owner;

    public Vehicle() {
        this.manufacturer = "Unknown";
        this.numberOfCylinders = 1;
        this.owner = "Unknown";
    }

    public Vehicle(String manufacturer, int numberOfCylinders, String owner) {
        setManufacturer(manufacturer);
        setNumberOfCylinders(numberOfCylinders);
        setOwner(owner);
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getNumberOfCylinders() {
        return numberOfCylinders;
    }

    public String getOwner() {
        return owner;
    }

    public void setManufacturer(String manufacturer) {
        if (manufacturer == null) throw new IllegalArgumentException("Manufacturer cannot be null.");
        this.manufacturer = manufacturer;
    }

    public void setNumberOfCylinders(int numberOfCylinders) {
        if (numberOfCylinders <= 0) throw new IllegalArgumentException("Number of cylinders must be greater than 0.");
        this.numberOfCylinders = numberOfCylinders;
    }

    public void setOwner(String owner) {
        if (owner == null) throw new IllegalArgumentException("Owner cannot be null.");
        this.owner = owner;
    }

    public boolean equals(Vehicle other) {
        if (other == null) return false;
        return this.manufacturer.equals(other.manufacturer)
            && this.numberOfCylinders == other.numberOfCylinders
            && this.owner.equals(other.owner);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Vehicle)) return false;
        return equals((Vehicle) obj);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Manufacturer's Name: ").append(manufacturer).append(System.lineSeparator());
        sb.append("Number Of Cylinders: ").append(numberOfCylinders).append(System.lineSeparator());
        sb.append("Owner's Name: ").append(owner);
        return sb.toString();
    }
}
