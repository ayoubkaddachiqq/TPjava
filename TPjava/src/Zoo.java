public class Zoo {
    Animal[] animals = new Animal[25];
    String name;
    String city;
    int nbrCages;

    public Zoo(String n,String c,int nbr){
        this.name=n;
        this.city=c;
        this.nbrCages=nbr;
    }

    void displayZoo(){
        System.out.println("nom : " + this.name);
        System.out.println("city : " + this.city);
        System.out.println("nombre de cages : " + this.nbrCages);
    }
    public String gitoString(){
        return "Zoo{name=" + name + ", city=" + city +", cages=" + nbrCages + "}";
    }

}
