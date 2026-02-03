public class Animal {
    String family;
    String name;
    int age;
    boolean isMammal;

    public Animal( String f, String n, int a,boolean im){
        this.isMammal=im;
        this.name=n;
        this.family=f;
        this.age=a;
    }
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
