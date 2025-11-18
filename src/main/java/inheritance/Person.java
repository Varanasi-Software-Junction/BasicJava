package inheritance;

public class Person {

    String name, address;
    int age;

    public Person(String n, String a, int ag) {
        name = n;
        address = a;
        age = ag;
    }

    @Override
    public String toString() {
        return String.format("Name: %s, Age: %s, Address: %s", name, age, address);
    }

    public static void main(String[] args) {
        Person p1 = new Person("Mahendra Singh Dhoni", "Ranchi", 10);
        System.out.println(p1);
        Employee e1 = new Employee("Mahendra Singh Dhoni", "Ranchi", 10, "Secretary", 1000);
        System.out.println(e1);
        Manager m1 = new Manager("Gautam Gambhir", "Delhi", 20, "Coach", 30, "Cricket", e1);
        System.out.println(m1);
    }
}
