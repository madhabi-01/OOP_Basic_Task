// Dog.java
public class Dog {
    private String name;
    private String breed;
    public Dog(String name, String breed) {this.name = name;this.breed = breed; }
    public void setName(String name) {this.name = name; }
    public void setBreed(String breed) {this.breed = breed;}
    public void printInfo() {
        System.out.println(name + " is a " + breed + ".");}
    public static void main(String[] args) {
        // Create Dog objects
        Dog dog1 = new Dog("Tomy", "German Shepherd");
        Dog dog2 = new Dog("Yeotan", "Pomeranian");
        dog1.printInfo();
        dog2.printInfo();
        System.out.println("\nSet the new Breed of dog1 and new name of dog2:");
        // Update attributes
        dog1.setName("Mongmong"); dog1.setBreed("Poodle");
        dog2.setName("Baam"); dog2.setBreed("Siberian Husky");
        // Print updated info
        System.out.println(" Now " + dog1.name + " is the name of " + dog1.breed + " dog.");
        System.out.println(" Now " + dog2.name + " is the name of " + dog2.breed + " dog.");}}