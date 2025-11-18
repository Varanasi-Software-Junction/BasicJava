
package inheritance;


public class Employee extends Person {
    String post;
    int salary;
    public Employee(String n, String a, int ag, String p,int s)
    {
        super(n, a, ag);
        post=p;
        salary=s;
    }

    @Override
    public String toString() {
        return String.format("%s, Post: %s, Salary: %s",super.toString(),post,salary );
    }
    
    
}
