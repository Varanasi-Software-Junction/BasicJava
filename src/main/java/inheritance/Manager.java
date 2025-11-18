package inheritance;

public class Manager extends Employee {

    String department;
    Employee secretary;

    public Manager(String n, String a, int ag, String p, int s, String dep, Employee sec) {
        super(n, a, ag, p, s);
        department = dep;
        secretary = sec;

    }

    public String toString() {
        return String.format("%s, Department: %s, Secretary: %s", super.toString(), department, secretary);
    }
}
