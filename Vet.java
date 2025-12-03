public class Vet {
    private String name;

    public Vet(String name) {
        this.name = name;
    }

    public void vaccinate(Animal animal) {
        System.out.println(name + " is vaccinating.");

        if (animal instanceof Dog) {
            Dog d = (Dog) animal;
            System.out.println("Dog has been vaccinated: " + d);
        }
        else if (animal instanceof Cat) {
            Cat c = (Cat) animal;
            System.out.println("Cat has been vaccinated: " + c);
        }
    }
}


