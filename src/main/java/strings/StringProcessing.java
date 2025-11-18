package strings;

import inheritance.Employee;

public class StringProcessing {

    public static void main(String[] args) {
        String str = "This is a String";
        int n = str.indexOf("i");
        System.out.println(n);
        n = str.lastIndexOf("i");
        System.out.println(n);
        Employee e1 = new Employee("Mahendra Singh Dhoni", "Ranchi", 10, "Wicket Keeper", 1000);
        System.out.println(e1);

    }
}
/*   
00000
0000
000
00
0

0000
00
*/
