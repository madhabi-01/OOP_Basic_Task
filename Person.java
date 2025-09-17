// Person.java
public class Person {
    private String name;
    private int age;
    public Person(String name, int age) {
        this.name = name;
        this.age = age; }
    public void setName(String name) {
        this.name = name;}
    public void setAge(int age) {
        this.age = age;}
    public void printInfo() {
        System.out.println(name + " was " + age + " years old."); }
    public static void main(String[] args) {
        Person person1 = new Person("Prapti", 11);
        Person person2 = new Person("Sayonti", 12);
        // Print initial info
        person1.printInfo();
        person2.printInfo();
        System.out.println("\nSet new age and name:");
        // Update info
        person1.setAge(23);
        person2.setAge(24);
        // Print updated info
        System.out.println(person1.name + " is now " + person1.age + " years old.");
        System.out.println(person2.name + " is now " + person2.age + " years old.");}}