package assignment_1;

public class Assignment1Odd {
    // Q1: Clone an Array
    public static int[] cloneArray(int[] arr) {
        int[] copy = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }

        return copy;
    }

    // Q3: Remove a Specific Element
    public static int[] removeElement(int[] arr, int value) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != value) {
                count++;
            }
        }

        int[] result = new int[count];
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != value) {
                result[j] = arr[i];
                j++;
            }
        }

        return result;
    }

    // Node Class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            next = null;
        }
    }

    // Q5: Concatenate Two Linked Lists
    public static Node concatenate(Node head1, Node head2) {
        if (head1 == null) {
            return head2;
        }

        Node temp = head1;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = head2;

        return head1;
    }

    // Q7: Search in Singly Linked List
    public static int search(Node head, int value) {
        Node temp = head;
        int position = 0;

        while (temp != null) {
            if (temp.data == value) {
                return position;
            }

            temp = temp.next;
            position++;
        }

        return -1;
    }

    // Q9: Remove Node at Specific Position
    public static Node delete(Node head, int position) {
        if (head == null) {
            return null;
        }

        if (position == 0) {
            return head.next;
        }

        Node temp = head;

        for (int i = 0; i < position - 1; i++) {
            if (temp.next == null) {
                return head;
            }

            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
        }

        return head;
    }

    // Doubly Node Class
    static class DNode {
        int data;
        DNode next;
        DNode prev;
    }

    // Q11: Reverse Traversal of Doubly Linked List
    public static void reversePrint(DNode tail) {
        DNode temp = tail;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    // Circular Node Class
    static class CNode {
        int data;
        CNode next;

        CNode(int data) {
            this.data = data;
            next = null;
        }
    }

    // Q13: Insert in Circular Linked List
    public static CNode insert(CNode head, int value, int position) {
        CNode newNode = new CNode(value);

        if (head == null) {
            if (position == 0) {
                newNode.next = newNode;
                return newNode;
            }

            return head;
        }

        if (position == 0) {
            CNode temp = head;

            while (temp.next != head) {
                temp = temp.next;
            }

            newNode.next = head;
            temp.next = newNode;

            return newNode;
        }

        CNode temp = head;

        for (int i = 0; i < position - 1; i++) {
            if (temp.next == head) {
                return head;
            }

            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;

        return head;
    }

    // Q15: Search in Circular Linked List
    public static int searchCircular(CNode head, int value) {
        if (head == null) {
            return -1;
        }

        CNode temp = head;
        int position = 0;

        do {
            if (temp.data == value) {
                return position;
            }

            temp = temp.next;
            position++;

        } while (temp != head);

        return -1;
    }
}
