import java.util.ArrayList;

//Brian Porras 
//Jonathan Ruiz
//Diego Zamora
//Rafael Porras

public class PetManager {

    private ArrayList<Pet> petList;

    public PetManager() {
        petList = new ArrayList<>();
    }

    public boolean addPets(Pet pet) {
        if (pet == null) {
            System.out.println("Pet null");
            return false;
        }
        petList.add(pet);
        return true;
    }

    public boolean removePet(Pet deletePet) {
        if (deletePet == null) {
            System.out.println("Pet null");
            return false;
        }
        for (Pet pet : petList) {
            if (deletePet.equals(pet)) {
                petList.remove(pet);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Pet> getPets() {
        return petList;
    }

    public boolean updatePets(Pet updatePet) {
        if (updatePet == null) {
            System.out.println("Pet null");
            return false;
        }

        for (int i = 0; i < petList.size(); i++) {
            if (updatePet.equals(petList.get(i))) {
                petList.set(i, updatePet);
                return true;
            }
        }
        return false;

    }

}
