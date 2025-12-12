public class Service {
    private String serviceName;
    private double price;
    private Date serviceDate;

    public Service() {
        this.serviceName = "";
        this.price = 0.0;
        this.serviceDate = new Date();
    }

    public Service(String serviceName, double price, Date serviceDate) {
        this.serviceName = serviceName;
        this.price = price;
        this.serviceDate = serviceDate;
    }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Date getServiceDate() { return serviceDate; }
    public void setServiceDate(Date serviceDate) { this.serviceDate = serviceDate; }

    public void printInfo() {
        System.out.println("Service: " + serviceName);
        System.out.println("Price: " + price);
        System.out.print("Date: ");
        serviceDate.printInfo();
    }
}
