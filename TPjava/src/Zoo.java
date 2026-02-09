public class Zoo {
    Animal[] animals = new Animal[25];
    int animalCount;
    String name;
    String city;
    final int CAGE_MAX = 25;

    public Zoo(String n,String c){
        this.name=n;
        this.city=c;

        this.animals = new Animal[CAGE_MAX];
        animalCount=0;
    }

    void displayZoo(){
        System.out.println("nom : " + this.name);
        System.out.println("city : " + this.city);
        System.out.println("nombre de cages : " + this.CAGE_MAX);
    }
    public String toString (){

        return "Zoo{name=" + name + ", city=" + city +", cages=" + CAGE_MAX + "}";
    }

    boolean addAnimal(Animal animal){

        if(searchAnimal(animal) != -1){
            System.out.println("animal already exists ");
            return false;
        }

        if (animalCount < animals.length) {
            animals[animalCount] = animal;
            animalCount++;
            return true;
        }

        return false;

    }

    public void afficherAnimaux(){
        for(int i=0 ; i<animalCount ; i++)
            System.out.println(animals[i]);
    }

    public int searchAnimal(Animal animal){
        for(int i = 0 ; i < animalCount ; i++){
            if (animal.name == animals[i].name)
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
