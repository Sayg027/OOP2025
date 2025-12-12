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

    public void addService(Service service) {
        services.add(service);
    }

    public double getTotalServiceCost() {
        double sum = 0;
        for (Service s : services) {
            sum += s.getPrice();
        }
        return sum;
    }

    public void printFullInfo() {
        System.out.println("Model: " + model);
        System.out.println("Type: " + carType);
        System.out.println("Owner:");
        owner.printInfo();
        System.out.println("Services:");
        for (Service s : services) {
            s.printInfo();
            System.out.println();
        }
    }

    public void printShortInfo() {
        System.out.println(
                "Model: " + model +
                        ", Owner: " + owner.getName() +
                        ", Total services cost: " + getTotalServiceCost()
        );
    }
}
