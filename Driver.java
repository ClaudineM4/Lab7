public class Driver {
    public static void main(String[] args) {

        Dog dog = new Dog("Rex", 5, "German Shepherd");
        Cat cat = new Cat("Misty", 3, "White");

        Vet vet = new Vet("Dr. Smith");

        vet.vaccinate(dog);
        System.out.println();
        vet.vaccinate(cat);
    }
}