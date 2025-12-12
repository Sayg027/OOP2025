import java.util.ArrayList;
import java.util.List;

public class Car {
    private String model;
    private CarType carType;
    private Person owner;
    private List<Service> services;

    public Car() {
        this.model = "";
        this.carType = CarType.SEDAN;
        this.owner = new Person();
        this.services = new ArrayList<>();
    }

    public Car(String model, CarType carType, Person owner) {
        this.model = model;
        this.carType = carType;
        this.owner = owner;
        this.services = new ArrayList<>();
    }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public CarType getCarType() { return carType; }
    public void setCarType(CarType carType) { this.carType = carType; }

    public Person getOwner() { return owner; }
    public void setOwner(Person owner) { this.owner = owner; }

    public void addService(Service service) { services.add(service); }

    public double getTotalServiceCost() {
        double sum = 0;
        for (Service s : services) sum += s.getPrice();
        return sum;
    }

    public String shortInfo() {
        return "CarShort{" +
                "model='" + model + '\'' +
                ", ownerName='" + owner.getName() + " " + owner.getSurname() + '\'' +
                ", totalCost=" + getTotalServiceCost() +
                '}';
    }

    @Override
    public String toString() {
        return "Car{" +
                "model='" + model + '\'' +
                ", carType=" + carType +
                ", owner=" + owner +
                ", services=" + services +
                '}';
    }
}
