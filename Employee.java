// Employee.java
public class Employee {
    private String name;
    private String jobTitle;
    private double salary;
    public Employee(String name, String jobTitle, double salary) {
        this.name = name;this.jobTitle = jobTitle;this.salary = salary;}
    public void raiseSalary(double percentage) { salary += salary * (percentage / 100); }
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Salary: " + salary);}
    public static void main(String[] args) {
        Employee emp1 = new Employee("Hunk", "HR Manager", 60000.0);
        Employee emp2 = new Employee("Andru", "Software Engineer", 80000.0);
        System.out.println("Employee Details:");
        emp1.display();
        emp2.display();
        // Raise salary
        System.out.println("\nAfter raising salary:");
        System.out.println("8% for 'Hunk':");
        emp1.raiseSalary(8);  // 8% raise
        emp1.display();
        System.out.println("\n12% for 'Andru':");
        emp2.raiseSalary(12); // 12% raise
        emp2.display();}}