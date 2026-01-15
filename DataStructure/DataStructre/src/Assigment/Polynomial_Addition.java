package Assigment;
import java.util.LinkedList;
import java.util.Scanner;
class Pnode {
    int power;
    float co;
    Pnode(float co, int power) {
        this.co = co;
        this.power = power;
    }
}
public class Polynomial_Addition {
    static LinkedList<Pnode> inputPolynomial(Scanner in) {
        LinkedList<Pnode> list = new LinkedList<>();
        System.out.print("\nEnter highest power: ");
        int hp = in.nextInt();
        for (int i = hp; i >= 0; i--) {
            System.out.print("Enter coefficient for power " + i + ": ");
            float co = in.nextFloat();
            if (co != 0) {
                list.add(new Pnode(co, i));  // Add only non-zero terms
            }
        }
        return list;
    }
    static void printPolynomial(LinkedList<Pnode> poly) {
        System.out.print("\nPolynomial: ");
        for (Pnode item : poly) {
            System.out.print(item.co + "X^" + item.power + " + ");
        }
        System.out.println();
    }
    static LinkedList<Pnode> addPolynomials(LinkedList<Pnode> list1, LinkedList<Pnode> list2) {
        LinkedList<Pnode> ans = new LinkedList<>();
        int i1 = 0, i2 = 0;
        while (i1 < list1.size() && i2 < list2.size()) {
            Pnode e1 = list1.get(i1);
            Pnode e2 = list2.get(i2);
            if (e1.power == e2.power) {
                ans.add(new Pnode(e1.co + e2.co, e1.power));
                i1++;
                i2++;
            }
            else if (e1.power > e2.power) {
                ans.add(new Pnode(e1.co, e1.power));
                i1++;
            }
            else {
                ans.add(new Pnode(e2.co, e2.power));
                i2++;
            }
        }
        while (i1 < list1.size()) {
            Pnode e1 = list1.get(i1++);
            ans.add(new Pnode(e1.co, e1.power));
        }
        while (i2 < list2.size()) {
            Pnode e2 = list2.get(i2++);
            ans.add(new Pnode(e2.co, e2.power));
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Polynomial 1:");
        LinkedList<Pnode> poly1 = inputPolynomial(in);
        printPolynomial(poly1);
        System.out.println("Enter Polynomial 2:");
        LinkedList<Pnode> poly2 = inputPolynomial(in);
        printPolynomial(poly2);
        LinkedList<Pnode> result = addPolynomials(poly1, poly2);
        System.out.println("\nResult of Addition:");
        printPolynomial(result);
    }
}
