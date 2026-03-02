package tn.esprit.gestionzoo.entities;

public class Animal {
    private String family;
    private String name;
    private int age;
    private boolean isMammal;

    public Animal( String f, String n, int a,boolean im){
        this.isMammal=im;
        this.name=n;
        this.family=f;
        setAge(a);
    }

    public String getFamily() { return family; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public boolean isIsMammal() { return isMammal; }

    public void setFamily(String family) { this.family = family; }
    public void setName(String name) { this.name = name; }

    public void setAge(int age) {
        if (age >= 0) { // Instruction 18 : Age ne peut pas être négatif
            this.age = age;
        } else {
            System.out.println("L'âge ne peut pas être négatif.");
        }
    }

    public void setIsMammal(boolean isMammal) { this.isMammal = isMammal; }

    public void displayAnimal(){
        System.out.println("nom : " + this.name);
        System.out.println("family : " + this.family);
        System.out.println("age : " + this.age);
        System.out.println("isMammal? : " + this.isMammal);
    }

    public String toString() {
        return "Animal{name=" + name + ", family=" + family + ", age=" + age + ", mammal=" + isMammal + "}";
    }
}
