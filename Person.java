import java.util.ArrayList;

public class Person {

    private String name;
    private int age;
    private PetManager petManager;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean addPets(Pet pet) {
        return petManager.addPets(pet);
    }

    public ArrayList<Pet> getPets() {
        return petManager.getPets();
    }

    public boolean removePet(Pet pet) {
        return petManager.removePet(pet);
    }

    public boolean updatePet(Pet pet, int position) {
        return petManager.updatePets(pet, position);
    }

}
