package Interface;

// Herbivore interface
interface Herbivore {
    public void eatPlants();
}


interface Carnivore {
    public void eatMeat();
}

// Human implements both interfaces
class Human implements Herbivore, Carnivore {

    public void eatPlants() {
        System.out.println("Human eats vegetables");
    }

    public void eatMeat() {
        System.out.println("Human eats meat");
    }
}

// Main class
public class InterfaceOops {

    public static void main(String[] args) {

        Human obj = new Human();
        obj.eatPlants();
        obj.eatMeat();
    }
}