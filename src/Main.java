public class Main {
    public static void main(String[] args) {

        Person p = new Person("Ivan", "Kartoplya", new Date(12, 5, 1998));
        Owner o = new Owner("Oleh", "Lev", new Date(1, 1, 1990),
                "DL-123456", "+380501112233");
        Dealer d = new Dealer("Anna", "Kokakola", new Date(20, 9, 1995),
                "DEAL-77", "AutoTrade LLC");

        Car car1 = new Car("Toyota Camry", CarType.SEDAN, p);
        Car car2 = new Car("BMW X5", CarType.SUV, o);
        Car car3 = new Car("Audi TT", CarType.COUPE, d);

        car1.addService(new Service("Oil change", 1200, new Date(10, 3, 2024)));
        car2.addService(new Service("Tire change", 2000, new Date(12, 3, 2024)));
        car2.addService(new Service("Diagnostics", 800, new Date(15, 3, 2024)));
        car3.addService(new Service("Polishing", 1500, new Date(20, 3, 2024)));

        System.out.println(car1.toString());
        System.out.println(car2.toString());
        System.out.println(car3.toString());

        System.out.println("----- SHORT -----");
        System.out.println(car1.shortInfo());
        System.out.println(car2.shortInfo());
        System.out.println(car3.shortInfo());

        System.out.println("----- COMPARE -----");
        System.out.println("car1 owner class = " + car1.getOwner().getClass().getSimpleName());
        System.out.println("car2 owner class = " + car2.getOwner().getClass().getSimpleName());
        System.out.println("car3 owner class = " + car3.getOwner().getClass().getSimpleName());
    }
}
