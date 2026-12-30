package assignment_1;

public class Main {
    public static void main(String[] args) {

        // Q1: Clone Array
        int[] arr = {10, 20, 30, 20, 40};
        int[] cloned = Assignment1Odd.cloneArray(arr);
        System.out.print("Q1 Cloned Array: ");
        for (int i = 0; i < cloned.length; i++) {
            System.out.print(cloned[i] + " ");
        }
        System.out.println();

        // Q3: Remove Specific Element
        int[] removed = Assignment1Odd.removeElement(arr, 20);
        System.out.print("Q3 After Remove 20: ");
        for (int i = 0; i < removed.length; i++) {
            System.out.print(removed[i] + " ");
        }
        System.out.println();

        // Q5: Concatenate Two Singly Linked Lists
        Assignment1Odd.Node h1 = new Assignment1Odd.Node(1);
        h1.next = new Assignment1Odd.Node(2);

        Assignment1Odd.Node h2 = new Assignment1Odd.Node(3);
        h2.next = new Assignment1Odd.Node(4);

        Assignment1Odd.Node merged = Assignment1Odd.concatenate(h1, h2);
        System.out.print("Q5 Concatenated List: ");
        Assignment1Odd.Node temp = merged;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();

        // Q7: Search in Singly Linked List
        int pos = Assignment1Odd.search(merged, 3);
        System.out.println("Q7 Position of 3: " + pos);

        // Q9: Delete Node at Specific Position
        merged = Assignment1Odd.delete(merged, 1);
        System.out.print("Q9 After Delete pos 1: ");
        temp = merged;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();

        // Q11: Reverse Print Doubly Linked List
        Assignment1Odd.DNode d1 = new Assignment1Odd.DNode();
        d1.data = 10;
        Assignment1Odd.DNode d2 = new Assignment1Odd.DNode();
        d2.data = 20;
        Assignment1Odd.DNode d3 = new Assignment1Odd.DNode();
        d3.data = 30;

        d1.next = d2;
        d2.prev = d1;
        d2.next = d3;
        d3.prev = d2;

        System.out.print("Q11 Doubly Reverse: ");
        Assignment1Odd.reversePrint(d3);

        // Q13: Insert in Circular Linked List
        Assignment1Odd.CNode headC = null;
        headC = Assignment1Odd.insert(headC, 5, 0);
        headC = Assignment1Odd.insert(headC, 15, 1);
        headC = Assignment1Odd.insert(headC, 25, 2);

        // Q15: Search in Circular Linked List
        int cPos = Assignment1Odd.searchCircular(headC, 15);
        System.out.println("Q15 Position of 15 in Circular: " + cPos);
    }
}
