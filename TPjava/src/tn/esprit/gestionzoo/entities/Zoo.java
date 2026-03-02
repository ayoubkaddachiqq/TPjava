package tn.esprit.gestionzoo.entities;

public class Zoo {
    private Animal[] animals = new Animal[25];
    private int animalCount;
    private String name;
    private String city;
    private final int CAGE_MAX = 25;

    public Zoo(String n,String c){
        setName(n);
        this.city=c;

        this.animals = new Animal[CAGE_MAX];
        animalCount=0;
    }

    public String getName() { return name; }
    public String getCity() { return city; }
    public int getAnimalCount() { return animalCount; }
    public Animal[] getAnimals() { return animals; }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) { // Instruction 18 : Nom non vide
            this.name = name;
        } else {
            System.out.println("Le nom du zoo ne peut pas être vide.");
        }
    }

    public void setCity(String city) { this.city = city; }

    public void displayZoo(){
        System.out.println("nom : " + this.name);
        System.out.println("city : " + this.city);
        System.out.println("nombre de cages : " + this.CAGE_MAX);
    }
    public String toString (){

        return "Zoo{name=" + name + ", city=" + city +", cages=" + CAGE_MAX + "}";
    }

    public boolean addAnimal(Animal animal) {
        if (isZooFull()) {
            System.out.println("Le zoo est plein.");
            return false;
        }

        if (searchAnimal(animal) != -1) {
            System.out.println("Cet animal existe déjà.");
            return false;
        }

        animals[animalCount] = animal;
        animalCount++;
        return true;
    }

    public void afficherAnimaux(){
        for(int i=0 ; i<animalCount ; i++)
            System.out.println(animals[i]);
    }

    public int searchAnimal(Animal animal){
        for(int i = 0 ; i < animalCount ; i++){
            if (animal.getName() == animals[i].getName())
                return i;
        }
        return -1 ;
    }

    public boolean removeAnimal(Animal animal){
        int index = searchAnimal(animal);

        if (index == -1) {
            return false;
        }

        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }

        animals[animalCount - 1] = null;
        animalCount--;

        return true;

    }

    public boolean isZooFull() {
        return animalCount == animals.length;
    }

    public Zoo compareZoo(Zoo z) {

        if (this.animalCount > z.animalCount) {
            return this;
        } else {
            return z;
        }
    }

}
