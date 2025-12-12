public class Main {
    public static void main(String[] args) {

        Person owner = new Person(
                "Ivan",
                "Kartoplya",
                new Date(12, 5, 1998)
        );

        Car car = new Car("Toyota Camry", CarType.SEDAN, owner);

        Service s1 = new Service(
                "Oil change",
                1200,
                new Date(10, 3, 2024)
        );

        Service s2 = new Service(
                "Brake repair",
                3500,
                new Date(22, 4, 2024)
        );

        car.addService(s1);
        car.addService(s2);

        car.printFullInfo();
        car.printShortInfo();
    }
}
