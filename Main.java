
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        PetManager petManager = new PetManager();
        Person person = new Person("Brian", 19);

        Pet pet1 = new Pet("Toby", "Perro");

        person.addPets(pet1);
        person.addPets(new Pet("Max", "Gato"));
        person.removePet(pet1);
        person.updatePet(new Pet("Boby", "Perro"), 0);
        ArrayList<Pet> listPets = person.getPets();

    }
}