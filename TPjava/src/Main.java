public class Main {
    public static void main(String[] args){
/*
        Animal lion = new Animal("lion","lou",10,true);
        Zoo myZoo = new Zoo("zoo","NewYork",25);

        Animal tigre = new Animal("tigre", "Simba", 5, true);
        Animal crocodile = new Animal("Reptile", "Crocky", 12, false);
        Animal elephant = new Animal("Mammifère", "Dumbo", 8, true);

        System.out.println("------------------------------------------");
        lion.displayAnimal();
        System.out.println("------------------------------------------");
        myZoo.displayZoo();
        System.out.println(myZoo);
        System.out.println(myZoo.toString());
*/
        Zoo myZoo = new Zoo("Esprit Zoo", "Tunis");

        Animal lion = new Animal("Félin", "Simba", 5, true);
        Animal tigre = new Animal("tigre", "Simba", 5, true);
        Animal crocodile = new Animal("Reptile", "Crocky", 12, false);
        Animal elephant = new Animal("Mammifère", "Dumbo", 8, true);

        boolean added = myZoo.addAnimal(lion);

        System.out.println("Ajout réussi ? " + added);

        myZoo.afficherAnimaux();
        System.out.println(myZoo.searchAnimal(lion));

        System.out.println(myZoo.removeAnimal(lion));
        myZoo.afficherAnimaux();

        Zoo z1 = new Zoo("Zoo1", "Tunis");
        Zoo z2 = new Zoo("Zoo2", "Sousse");

        z1.addAnimal(new Animal("Félin", "Simba", 5, true));
        z1.addAnimal(new Animal("Oiseau", "Rio", 2, false));

        z2.addAnimal(new Animal("Reptile", "Snake", 4, false));

        Zoo biggest = z1.compareZoo(z2);

        System.out.println("Zoo avec plus d’animaux : " + biggest.name);
    }

}
