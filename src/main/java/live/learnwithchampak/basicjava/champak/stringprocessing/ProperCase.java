package live.learnwithchampak.basicjava.champak.stringprocessing;

import java.util.Scanner;

public class ProperCase {

    public static void main(String[] args) {
//        Mahender Singh Dhoni
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name");
        String pcase = "";
        String name = sc.nextLine().trim().toLowerCase();
//        System.out.println(name);
        String[] names = name.split(" ");
        int n = names.length;
//        System.out.println(n);
        for (int i = 0; i <= n - 1; i++) {
            String s1 = names[i].substring(0, 1);
            s1 = s1.toUpperCase();
            String s2 = names[i].substring(1);
//            System.out.printf("%s\t%s\t%s\n", s1, s2, s1 + s2);
            pcase += s1 + s2 + " ";

        }

        System.out.println(pcase);
    }
//        System.out.println(pcase);
}
