public class Main {
    public static void main(String[] args){
      /*  Animal lion = new Animal();
        lion.family ="lion";
        lion.name ="l";
        lion.age =10;
        lion.isMammal =true;

        Zoo myZoo = new Zoo();
        myZoo.name ="myZoo";
        myZoo.city ="newyork";
        myZoo.nbrCages =25;
        */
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

    }

}
